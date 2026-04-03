package com.paperclip.unitconverter.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.paperclip.unitconverter.data.local.entity.FavoriteConversionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteConversionDao {

    @Query("SELECT * FROM favorite_conversions ORDER BY createdAt DESC")
    fun getAllFavorites(): Flow<List<FavoriteConversionEntity>>

    @Query("SELECT * FROM favorite_conversions WHERE categoryId = :categoryId ORDER BY createdAt DESC")
    fun getFavoritesByCategory(categoryId: String): Flow<List<FavoriteConversionEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_conversions WHERE fromUnitId = :fromUnitId AND toUnitId = :toUnitId)")
    suspend fun isFavorite(fromUnitId: String, toUnitId: String): Boolean

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertFavorite(favorite: FavoriteConversionEntity): Long

    @Query("DELETE FROM favorite_conversions WHERE fromUnitId = :fromUnitId AND toUnitId = :toUnitId")
    suspend fun deleteFavorite(fromUnitId: String, toUnitId: String)

    @Delete
    suspend fun deleteFavorite(favorite: FavoriteConversionEntity)

    @Query("DELETE FROM favorite_conversions")
    suspend fun deleteAllFavorites()
}
