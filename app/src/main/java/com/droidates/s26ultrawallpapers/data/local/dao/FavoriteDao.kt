package com.droidates.s26ultrawallpapers.data.local.dao

import androidx.room.*
import com.droidates.s26ultrawallpapers.data.local.entity.FavoriteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {
    @Query("SELECT * FROM s26ultrafavorites ORDER BY timestamp DESC")
    fun getAllFavorites(): Flow<List<FavoriteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(favorite: FavoriteEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(favorites: List<FavoriteEntity>)

    @Query("DELETE FROM s26ultrafavorites WHERE wallpaperId = :wallpaperId")
    suspend fun deleteFavorite(wallpaperId: String)

    @Query("SELECT EXISTS(SELECT 1 FROM s26ultrafavorites WHERE wallpaperId = :wallpaperId)")
    suspend fun isFavorite(wallpaperId: String): Boolean

    @Query("SELECT wallpaperId FROM s26ultrafavorites")
    suspend fun getAllFavoriteIds(): List<String>
} 