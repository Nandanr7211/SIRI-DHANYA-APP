package com.siridhanyahub.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val email: String,
    val name: String,
    val password: String, // In a real app, hash this!
    val isLoggedIn: Boolean = false
)
