package com.auditive.com.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import com.auditive.com.data.local.db.AccountDao
import com.auditive.com.data.local.db.AccountEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Bring-your-own-key: there is no shared Last.fm key anywhere in the app.
 * [apiKey]/[apiSecret] are blank until the user pastes their own key
 * (created at last.fm/api/account/create) in Settings → Integrations.
 * Every Last.fm call site treats a blank key as "no key" and skips itself.
 */
data class SessionData(
    val apiKey: String = "",
    val apiSecret: String = "",
    val sessionKey: String = "",
    val username: String = "",
    val isLoaded: Boolean = true,
) {
    val isAuthenticated: Boolean get() = isLoaded && username.isNotBlank()
    val hasApiKey: Boolean get() = apiKey.isNotBlank() && apiSecret.isNotBlank()
}

@Singleton
class SessionPreferences @Inject constructor(
    private val dataStore: DataStore<Preferences>,
    private val externalScope: CoroutineScope,
    private val accountDao: AccountDao,
) {
    private object Keys {
        val API_KEY = stringPreferencesKey("lw_apikey")
        val API_SECRET = stringPreferencesKey("lw_apisecret")
        val SESSION_KEY = stringPreferencesKey("lw_sessionkey")
        val USERNAME = stringPreferencesKey("lw_username")
        val GUEST_MODE = booleanPreferencesKey("lw_guest_mode")

        // Local account session state. The account row itself lives in
        // AccountDatabase; only the signed-in flag and lockout counters are here.
        val LOCAL_SIGNED_IN = booleanPreferencesKey("lw_local_signed_in")
        val LOCAL_ATTEMPTS = intPreferencesKey("lw_local_attempts")
        val LOCAL_LOCK_UNTIL = longPreferencesKey("lw_local_lock_until")
        val LOCAL_LOCK_COUNT = intPreferencesKey("lw_local_lock_count")
    }

    val session: StateFlow<SessionData> = dataStore.data
        .recoverPreferences("SessionPreferences")
        .map { p ->
            val storedKey = p.readSafely(Keys.API_KEY)
            val storedSecret = p.readSafely(Keys.API_SECRET)
            SessionData(
                apiKey = storedKey ?: "",
                apiSecret = storedSecret ?: "",
                sessionKey = p.readSafely(Keys.SESSION_KEY) ?: "",
                username = p.readSafely(Keys.USERNAME) ?: "",
                isLoaded = true,
            )
        }.stateIn(
        scope = externalScope,
        started = SharingStarted.Eagerly,
        initialValue = SessionData(
            apiKey = "",
            apiSecret = "",
            sessionKey = "",
            username = "",
            isLoaded = false,
        )
    )

    val currentSession: SessionData get() = session.value

    /**
     * Guest mode is the account-free onboarding path: the user skips both
     * YouTube Music and Last.fm and enters MainShell immediately. It is
     * persisted in the same DataStore so a previously-selected guest session
     * skips Login on the next cold start (see NavGraph LaunchGate). Any real
     * sign-in (YouTube or Last.fm) clears it; see [saveSession]/[setSignedIn].
     */
    val guestMode: StateFlow<Boolean> = dataStore.data
        .recoverPreferences("SessionPreferences.guestMode")
        .map { p -> p.readSafely(Keys.GUEST_MODE) ?: false }
        .stateIn(
            scope = externalScope,
            started = SharingStarted.Eagerly,
            initialValue = false,
        )

    val isGuestMode: Boolean get() = guestMode.value

    /** Email of the local account, or "" when none was created yet. */
    val localAccountEmail: StateFlow<String> = accountDao.observe()
        .map { account -> account?.email ?: "" }
        .stateIn(
            scope = externalScope,
            started = SharingStarted.Eagerly,
            initialValue = "",
        )

    /** True while the local email/password account is signed in. */
    val localAccountSignedIn: StateFlow<Boolean> = dataStore.data
        .recoverPreferences("SessionPreferences.localSignedIn")
        .map { p -> p.readSafely(Keys.LOCAL_SIGNED_IN) ?: false }
        .stateIn(
            scope = externalScope,
            started = SharingStarted.Eagerly,
            initialValue = false,
        )

    /** Creates the local account and signs it in. Returns a user-facing error on failure. */
    suspend fun createLocalAccount(email: String, password: String): Result<Unit> {
        val normalized = email.trim().lowercase()
        validateCredentials(normalized, password)?.let { return Result.failure(IllegalArgumentException(it)) }
        if (accountDao.first() != null) return Result.failure(IllegalStateException("An account already exists on this device"))

        val salt = randomSaltHex()
        accountDao.upsert(
            AccountEntity(
                email = normalized,
                passwordHash = hashPassword(password, salt),
                salt = salt,
                createdAtMillis = System.currentTimeMillis(),
            ),
        )
        dataStore.edit {
            it[Keys.LOCAL_SIGNED_IN] = true
            it[Keys.LOCAL_ATTEMPTS] = 0
            it.remove(Keys.LOCAL_LOCK_UNTIL)
            it[Keys.LOCAL_LOCK_COUNT] = 0
            it[Keys.GUEST_MODE] = false
        }
        return Result.success(Unit)
    }

    /** Signs in to the local account. Wrong attempts back off exponentially. */
    suspend fun signInLocal(email: String, password: String): Result<Unit> {
        val normalized = email.trim().lowercase()
        val prefs = dataStore.data.first()
        val lockUntil = prefs[Keys.LOCAL_LOCK_UNTIL] ?: 0L
        val now = System.currentTimeMillis()
        if (now < lockUntil) {
            val seconds = ((lockUntil - now) / 1000).coerceAtLeast(1)
            return Result.failure(IllegalStateException("Too many attempts. Try again in ${seconds}s"))
        }
        val account = accountDao.findByEmail(normalized)
            ?: return Result.failure(IllegalArgumentException("Email or password is not correct"))
        val valid = constantTimeEquals(hashPassword(password, account.salt), account.passwordHash)
        if (valid) {
            accountDao.markLogin(normalized, now)
            dataStore.edit {
                it[Keys.LOCAL_SIGNED_IN] = true
                it[Keys.LOCAL_ATTEMPTS] = 0
                it.remove(Keys.LOCAL_LOCK_UNTIL)
                it[Keys.LOCAL_LOCK_COUNT] = 0
                it[Keys.GUEST_MODE] = false
            }
            return Result.success(Unit)
        }
        val attempts = (prefs[Keys.LOCAL_ATTEMPTS] ?: 0) + 1
        dataStore.edit {
            it[Keys.LOCAL_ATTEMPTS] = attempts
            if (attempts >= 5) {
                // 30s, 60s, 2m, 4m ... capped at 10m, so repeated guessing
                // gets expensive without locking a legitimate user out forever.
                val lockCount = ((prefs[Keys.LOCAL_LOCK_COUNT] ?: 0) + 1).coerceAtMost(6)
                val lockMs = (30_000L shl (lockCount - 1)).coerceAtMost(600_000L)
                it[Keys.LOCAL_LOCK_UNTIL] = now + lockMs
                it[Keys.LOCAL_LOCK_COUNT] = lockCount
                it[Keys.LOCAL_ATTEMPTS] = 0
            }
        }
        return Result.failure(IllegalArgumentException("Email or password is not correct"))
    }

    suspend fun signOutLocal() {
        dataStore.edit { it[Keys.LOCAL_SIGNED_IN] = false }
    }

    private fun validateCredentials(email: String, password: String): String? = when {
        !email.contains('@') || email.length < 5 -> "Enter a valid email"
        password.length < 8 -> "Password must be at least 8 characters"
        else -> null
    }

    private fun randomSaltHex(): String {
        val bytes = ByteArray(16)
        java.security.SecureRandom().nextBytes(bytes)
        return bytes.joinToString("") { "%02x".format(it) }
    }

    private fun hashPassword(password: String, saltHex: String): String {
        val salt = saltHex.chunked(2).map { it.toInt(16).toByte() }.toByteArray()
        val spec = javax.crypto.spec.PBEKeySpec(password.toCharArray(), salt, 120_000, 256)
        val secret = javax.crypto.SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(spec).encoded
        spec.clearPassword()
        return secret.joinToString("") { "%02x".format(it) }
    }

    private fun constantTimeEquals(a: String, b: String): Boolean =
        java.security.MessageDigest.isEqual(a.toByteArray(), b.toByteArray())

    /** Enter account-free guest mode, clearing any stale Last.fm identity. */
    suspend fun enterGuestMode() {
        dataStore.edit {
            it.remove(Keys.SESSION_KEY)
            it.remove(Keys.USERNAME)
            it[Keys.GUEST_MODE] = true
        }
    }

    suspend fun setGuestMode(enabled: Boolean) {
        dataStore.edit {
            it[Keys.GUEST_MODE] = enabled
            if (enabled) {
                it.remove(Keys.SESSION_KEY)
                it.remove(Keys.USERNAME)
            }
        }
    }

    suspend fun exitGuestMode() {
        dataStore.edit { it[Keys.GUEST_MODE] = false }
    }

    suspend fun saveSession(username: String, sessionKey: String = "", apiKey: String = "", apiSecret: String = "") {
        dataStore.edit {
            it[Keys.USERNAME] = username.trim()
            it[Keys.SESSION_KEY] = sessionKey.trim()
            it[Keys.API_KEY] = apiKey.trim()
            it[Keys.API_SECRET] = apiSecret.trim()
            it[Keys.GUEST_MODE] = false
        }
    }

    suspend fun setApiCredentials(apiKey: String, apiSecret: String) {
        dataStore.edit {
            it[Keys.API_KEY] = apiKey
            it[Keys.API_SECRET] = apiSecret
        }
    }

    /** Direct sign-in — no token, no session exchange: the verified
     *  username is stored straight away as the signed-in identity. */
    suspend fun setSignedIn(username: String) {
        dataStore.edit {
            it[Keys.USERNAME] = username
            it[Keys.GUEST_MODE] = false
        }
    }

    /** Stores a real Last.fm session key (`sk`) obtained via
     *  auth.getMobileSession — the one signed call that needs a plaintext
     *  password, kept as a separate opt-in step from normal sign-in (see
     *  AuthRepository.obtainSessionKey) rather than required for everyone,
     *  since it's only needed to unlock scrobbling and track.scrobble.delete. */
    suspend fun setSessionKey(key: String) {
        dataStore.edit { it[Keys.SESSION_KEY] = key }
    }

    suspend fun signOut() {
        dataStore.edit {
            it.remove(Keys.SESSION_KEY)
            it.remove(Keys.USERNAME)
            it[Keys.GUEST_MODE] = false
            // The user's own API key/secret are intentionally kept, so a
            // disconnect never forces re-pasting the key to reconnect.
        }
    }

    /** Settings' "Log Out" — matches settings.js's logoutApiCredentials():
     *  clears username + API key/secret. Playlists and cached data are kept. */
    suspend fun logOutApiCredentials() {
        dataStore.edit {
            it.remove(Keys.USERNAME)
            it.remove(Keys.API_KEY)
            it.remove(Keys.API_SECRET)
            it[Keys.GUEST_MODE] = false
        }
    }

    /** Settings' "Clear Session" — matches settings.js's clearAllData():
     *  a full wipe. Since ThemePreferences shares this same DataStore
     *  instance, this also resets theme/accent settings back to defaults,
     *  exactly like the original's localStorage.clear(). */
    suspend fun clearAll() {
        dataStore.edit { it.clear() }
        // Privacy: "clear all data" must also remove the on-device account row.
        accountDao.clear()
    }
}

/**
 * Suspends until the underlying DataStore has completed its first emission so
 * callers never mistake the pre-load empty [SessionData] (`isLoaded == false`)
 * for a signed-out session during cold starts or process restoration.
 */
suspend fun SessionPreferences.awaitLoadedSession(): SessionData = session.first { it.isLoaded }
