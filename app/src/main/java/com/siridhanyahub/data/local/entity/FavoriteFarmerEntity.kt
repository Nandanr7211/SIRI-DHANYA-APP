package com.siridhanyahub.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_farmers")
data class FavoriteFarmerEntity(
    @PrimaryKey val id: String,
    val name: String,
    val district: String,
    val imageUrl: String
)
