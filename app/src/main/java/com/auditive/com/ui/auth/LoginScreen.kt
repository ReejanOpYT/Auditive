package com.auditive.com.ui.auth

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CloudDownload
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.PersonOutline
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.auditive.com.R
import androidx.compose.ui.unit.dp
import com.auditive.com.ui.common.adaptiveContentWidth
import com.auditive.com.ui.theme.ExpressivePillShape

/**
 * YouTube Music-first onboarding.
 *
 * First launch shows exactly two primary options:
 *  1. "Login with YouTube Music" — launches the existing YouTube Music web
 *     login flow (YouTubeLoginScreen / YtMusicAuthManager) to capture
 *     authentication cookies. Upon success the caller navigates to MainShell.
 *  2. "Continue as Guest" — persists guest mode (account-free) and enters
 *     MainShell immediately with local-first recommendations.
 *
 * Last.fm is intentionally NOT part of this path anymore. It lives in
 * Settings → Integrations / Scrobbling and is fully optional.
 */
@Composable
fun LoginScreen(
    onLoginWithYouTube: () -> Unit,
    onContinueAsGuest: () -> Unit,
    onRestoreBackupAndSignIn: ((String) -> Unit)? = null,
    onDismissError: (() -> Unit)? = null,
    errorMessage: String? = null,
    isBusy: Boolean = false,
    onOpenDownloads: (() -> Unit)? = null,
    onLocalSignIn: ((String, String) -> Unit)? = null,
    onLocalCreateAccount: ((String, String) -> Unit)? = null,
    onLocalSignOut: (() -> Unit)? = null,
    localAccountEmail: String = "",
    localAccountSignedIn: Boolean = false,
    localAuthError: String? = null,
    onDismissLocalAuthError: (() -> Unit)? = null,
    onOpenPrivacyPolicy: (() -> Unit)? = null,
    onOpenLegalNotice: (() -> Unit)? = null,
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    var localEmail by remember { mutableStateOf("") }
    var localPassword by remember { mutableStateOf("") }
    var localFormError by remember { mutableStateOf<String?>(null) }
    var showPassword by remember { mutableStateOf(false) }
    var acceptedTerms by remember { mutableStateOf(false) }
    var restoreReadError by remember {
        mutableStateOf(
            if (com.auditive.com.di.DataStoreModule.consumePrefsReset()) context.getString(R.string.login_prefs_reset) else null,
        )
    }
    val restoreBackupLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument(),
    ) { uri ->
        if (uri != null && onRestoreBackupAndSignIn != null) {
            coroutineScope.launch {
                val content = withContext(Dispatchers.IO) {
                    runCatching {
                        context.contentResolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() }
                            ?: error("Could not read this backup")
                    }
                }
                content.onSuccess {
                    restoreReadError = null
                    onRestoreBackupAndSignIn(it)
                }.onFailure {
                    restoreReadError = it.message ?: "Could not read this backup"
                }
            }
        }
    }

    Scaffold { padding ->
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .adaptiveContentWidth(maxWidth = 480.dp)
                    .windowInsetsPadding(WindowInsets.safeDrawing)
                    .padding(padding)
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                Box(Modifier.padding(bottom = 12.dp), contentAlignment = Alignment.Center) {
                    Surface(shape = RoundedCornerShape(24.dp), color = MaterialTheme.colorScheme.primaryContainer) {
                        Icon(
                            imageVector = Icons.Rounded.MusicNote,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(16.dp).size(32.dp),
                        )
                    }
                }
                Text(stringResource(R.string.set_about_title), style = MaterialTheme.typography.headlineMedium)
                Text(
                    stringResource(R.string.login_tagline),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
                Spacer(Modifier.height(32.dp))

                // 1. Primary: YouTube Music login.
                Button(
                    onClick = onLoginWithYouTube,
                    enabled = !isBusy,
                    shapes = ButtonDefaults.shapes(),
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                ) {
                    Icon(
                        Icons.Rounded.PlayCircle,
                        contentDescription = null,
                        modifier = Modifier.padding(end = 8.dp),
                    )
                    Text(stringResource(R.string.login_yt))
                }
                Spacer(Modifier.height(12.dp))

                // 2. Primary: Guest mode (account-free, local-first).
                OutlinedButton(
                    onClick = onContinueAsGuest,
                    enabled = !isBusy,
                    shapes = ButtonDefaults.shapes(),
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                ) {
                    Icon(
                        Icons.Rounded.PersonOutline,
                        contentDescription = null,
                        modifier = Modifier.padding(end = 8.dp),
                    )
                    Text(stringResource(R.string.login_guest))
                }
                Spacer(Modifier.height(12.dp))
                Text(
                    stringResource(R.string.login_guest_desc),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )

                if (onLocalSignIn != null) {
                    Spacer(Modifier.height(24.dp))
                    Text(
                        "Email account",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = localEmail,
                        onValueChange = {
                            localEmail = it
                            localFormError = null
                        },
                        label = { Text("Email") },
                        singleLine = true,
                        enabled = !isBusy,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = localPassword,
                        onValueChange = {
                            localPassword = it
                            localFormError = null
                        },
                        label = { Text("Password") },
                        singleLine = true,
                        enabled = !isBusy,
                        visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        trailingIcon = {
                            IconButton(onClick = { showPassword = !showPassword }) {
                                Icon(
                                    if (showPassword) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                                    contentDescription = null,
                                )
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                    )
                    if (localPassword.isNotEmpty()) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                tint = if (localPassword.length >= 8) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
                                modifier = Modifier.size(16.dp),
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                "At least 8 characters",
                                style = MaterialTheme.typography.bodySmall,
                                color = if (localPassword.length >= 8) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Button(
                            onClick = {
                                if (localEmail.isBlank() || localPassword.isBlank()) {
                                    localFormError = "Enter your email and password"
                                } else {
                                    onLocalSignIn(localEmail, localPassword)
                                }
                            },
                            enabled = !isBusy,
                            shapes = ButtonDefaults.shapes(),
                            modifier = Modifier.weight(1f),
                        ) { Text("Sign in") }
                        OutlinedButton(
                            onClick = {
                                if (localEmail.isBlank() || localPassword.isBlank()) {
                                    localFormError = "Enter your email and password"
                                } else {
                                    onLocalCreateAccount?.invoke(localEmail, localPassword)
                                }
                            },
                            enabled = !isBusy && acceptedTerms,
                            shapes = ButtonDefaults.shapes(),
                            modifier = Modifier.weight(1f),
                        ) { Text("Create") }
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = acceptedTerms, onCheckedChange = { acceptedTerms = it })
                        Text(
                            "I agree to the Privacy Policy and Legal Notice",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.weight(1f),
                        )
                    }
                    Row {
                        if (onOpenPrivacyPolicy != null) {
                            TextButton(onClick = onOpenPrivacyPolicy) { Text("Privacy Policy") }
                        }
                        if (onOpenLegalNotice != null) {
                            TextButton(onClick = onOpenLegalNotice) { Text("Legal Notice") }
                        }
                    }
                    Text(
                        "Songs and playlists stay on this device. Use Backup & Restore to move them.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    if (localAccountSignedIn && localAccountEmail.isNotBlank()) {
                        Spacer(Modifier.height(4.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp),
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                "Signed in as $localAccountEmail",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.weight(1f),
                            )
                            if (onLocalSignOut != null) {
                                TextButton(onClick = onLocalSignOut) { Text("Sign out") }
                            }
                        }
                    }
                    val localVisibleError = localAuthError ?: localFormError
                    if (localVisibleError != null) {
                        Spacer(Modifier.height(4.dp))
                        Text(
                            localVisibleError,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error,
                        )
                        if (onDismissLocalAuthError != null) {
                            TextButton(onClick = {
                                localFormError = null
                                onDismissLocalAuthError()
                            }) { Text(stringResource(R.string.gen_dismiss)) }
                        }
                    }
                }

                if (onRestoreBackupAndSignIn != null) {
                    Spacer(Modifier.height(16.dp))
                    OutlinedButton(
                        onClick = { com.auditive.com.ui.common.launchSafely(restoreBackupLauncher, arrayOf("application/json", "text/plain", "*/*"), context) },
                        enabled = !isBusy,
                        shapes = ButtonDefaults.shapes(),
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                    ) {
                        Icon(
                            Icons.Rounded.CloudDownload,
                            contentDescription = null,
                            modifier = Modifier.padding(end = 8.dp),
                        )
                        Text(stringResource(R.string.login_restore))
                    }
                }

                if (onOpenDownloads != null) {
                    Spacer(Modifier.height(8.dp))
                    TextButton(onClick = onOpenDownloads) {
                        Icon(
                            imageVector = Icons.Rounded.Download,
                            contentDescription = null,
                            modifier = Modifier.padding(end = 6.dp),
                        )
                        Text(stringResource(R.string.login_downloads))
                    }
                }

                val visibleError = errorMessage ?: restoreReadError
                if (visibleError != null) {
                    Spacer(Modifier.height(16.dp))
                    Text(visibleError, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                    Spacer(Modifier.height(4.dp))
                    if (onDismissError != null) {
                        TextButton(onClick = {
                            restoreReadError = null
                            onDismissError()
                        }) { Text(stringResource(R.string.gen_dismiss)) }
                    }
                }
            }
        }
    }
}
