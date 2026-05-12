package com.siridhanyahub.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.siridhanyahub.data.local.entity.FavoriteFarmerEntity
import com.siridhanyahub.data.local.entity.FavoriteHealthTipEntity
import com.siridhanyahub.data.local.entity.FavoriteRecipeEntity
import com.siridhanyahub.data.local.entity.UserEntity

@Database(
    entities = [
        FavoriteRecipeEntity::class,
        FavoriteFarmerEntity::class,
        FavoriteHealthTipEntity::class,
        UserEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun favoritesDao(): FavoritesDao
    abstract fun userDao(): UserDao
}
