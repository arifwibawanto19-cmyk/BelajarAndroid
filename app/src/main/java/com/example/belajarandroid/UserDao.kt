package com.example.belajarandroid

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun registerUser(user: User)

    @Query("SELECT * FROM user_table WHERE username = :usernameInput AND password = :passwordInput LIMIT 1")
    fun checkLogin(usernameInput: String, passwordInput: String): User?
}