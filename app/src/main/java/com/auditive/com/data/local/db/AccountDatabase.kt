package com.auditive.com.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase

/**
 * Separate from [AppDatabase] on purpose: account changes must never force a
 * destructive migration of the user's playlists, downloads and stats.
 */
@Database(
    entities = [AccountEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class AccountDatabase : RoomDatabase() {
    abstract fun accountDao(): AccountDao
}
