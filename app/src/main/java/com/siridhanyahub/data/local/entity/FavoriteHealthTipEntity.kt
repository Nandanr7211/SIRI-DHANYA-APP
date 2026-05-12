package com.siridhanyahub.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_health_tips")
data class FavoriteHealthTipEntity(
    @PrimaryKey val id: String,
    val milletName: String,
    val imageUrl: String
)
