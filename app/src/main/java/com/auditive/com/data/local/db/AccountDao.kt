package com.auditive.com.data.local.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AccountDao {
    @Query("SELECT * FROM accounts LIMIT 1")
    fun observe(): Flow<AccountEntity?>

    @Query("SELECT * FROM accounts WHERE email = :email LIMIT 1")
    suspend fun findByEmail(email: String): AccountEntity?

    @Query("SELECT * FROM accounts LIMIT 1")
    suspend fun first(): AccountEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(account: AccountEntity)

    @Query("UPDATE accounts SET lastLoginAtMillis = :at WHERE email = :email")
    suspend fun markLogin(email: String, at: Long)

    @Query("DELETE FROM accounts")
    suspend fun clear()
}
