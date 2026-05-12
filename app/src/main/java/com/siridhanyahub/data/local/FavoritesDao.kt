package com.siridhanyahub.data.local

import androidx.room.*
import com.siridhanyahub.data.local.entity.FavoriteFarmerEntity
import com.siridhanyahub.data.local.entity.FavoriteHealthTipEntity
import com.siridhanyahub.data.local.entity.FavoriteRecipeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoritesDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecipe(recipe: FavoriteRecipeEntity)

    @Delete
    suspend fun deleteRecipe(recipe: FavoriteRecipeEntity)

    @Query("SELECT * FROM favorite_recipes")
    fun getAllFavoriteRecipes(): Flow<List<FavoriteRecipeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFarmer(farmer: FavoriteFarmerEntity)

    @Delete
    suspend fun deleteFarmer(farmer: FavoriteFarmerEntity)

    @Query("SELECT * FROM favorite_farmers")
    fun getAllFavoriteFarmers(): Flow<List<FavoriteFarmerEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHealthTip(tip: FavoriteHealthTipEntity)

    @Delete
    suspend fun deleteHealthTip(tip: FavoriteHealthTipEntity)

    @Query("SELECT * FROM favorite_health_tips")
    fun getAllFavoriteHealthTips(): Flow<List<FavoriteHealthTipEntity>>
}
