package com.example.belajarandroid

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_table")
data class User(
    @PrimaryKey
    val id: Int = 0,
    val username: String,
    val firstName: String,
    val lastName: String,
    val password: String
)