package com.auditive.com.data.local.db

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * One on-device Auditive account.
 *
 * Privacy: the password is never stored. [passwordHash] is PBKDF2-HMAC-SHA1
 * over a random per-account [salt], both hex-encoded. [email] is the primary
 * key and the only personal field kept.
 */
@Entity(tableName = "accounts")
data class AccountEntity(
    @PrimaryKey val email: String,
    val passwordHash: String,
    val salt: String,
    val createdAtMillis: Long,
    val lastLoginAtMillis: Long? = null,
)
