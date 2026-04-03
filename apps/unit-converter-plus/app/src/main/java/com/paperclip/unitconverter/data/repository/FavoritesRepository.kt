package com.paperclip.unitconverter.data.repository

import com.paperclip.unitconverter.data.local.dao.FavoriteConversionDao
import com.paperclip.unitconverter.data.local.entity.FavoriteConversionEntity
import com.paperclip.unitconverter.data.model.ConversionUnit
import com.paperclip.unitconverter.data.model.UnitCategory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FavoritesRepository @Inject constructor(
    private val favoriteDao: FavoriteConversionDao
) {
    fun getAllFavorites(): Flow<List<FavoriteItem>> {
        return favoriteDao.getAllFavorites().map { entities ->
            entities.mapNotNull { entity ->
                val fromUnit = ConversionUnit.fromId(entity.fromUnitId)
                val toUnit = ConversionUnit.fromId(entity.toUnitId)
                val category = UnitCategory.fromId(entity.categoryId)
                if (fromUnit != null && toUnit != null && category != null) {
                    FavoriteItem(
                        id = entity.id,
                        fromUnit = fromUnit,
                        toUnit = toUnit,
                        category = category,
                        createdAt = entity.createdAt
                    )
                } else null
            }
        }
    }

    fun getFavoritesByCategory(category: UnitCategory): Flow<List<FavoriteItem>> {
        return favoriteDao.getFavoritesByCategory(category.id).map { entities ->
            entities.mapNotNull { entity ->
                val fromUnit = ConversionUnit.fromId(entity.fromUnitId)
                val toUnit = ConversionUnit.fromId(entity.toUnitId)
                val cat = UnitCategory.fromId(entity.categoryId)
                if (fromUnit != null && toUnit != null && cat != null) {
                    FavoriteItem(
                        id = entity.id,
                        fromUnit = fromUnit,
                        toUnit = toUnit,
                        category = cat,
                        createdAt = entity.createdAt
                    )
                } else null
            }
        }
    }

    suspend fun isFavorite(fromUnit: ConversionUnit, toUnit: ConversionUnit): Boolean {
        return favoriteDao.isFavorite(fromUnit.id, toUnit.id)
    }

    suspend fun addFavorite(fromUnit: ConversionUnit, toUnit: ConversionUnit) {
        val entity = FavoriteConversionEntity(
            fromUnitId = fromUnit.id,
            toUnitId = toUnit.id,
            categoryId = fromUnit.category.id
        )
        favoriteDao.insertFavorite(entity)
    }

    suspend fun removeFavorite(fromUnit: ConversionUnit, toUnit: ConversionUnit) {
        favoriteDao.deleteFavorite(fromUnit.id, toUnit.id)
    }

    suspend fun removeFavorite(item: FavoriteItem) {
        favoriteDao.deleteFavorite(
            FavoriteConversionEntity(
                id = item.id,
                fromUnitId = item.fromUnit.id,
                toUnitId = item.toUnit.id,
                categoryId = item.category.id,
                createdAt = item.createdAt
            )
        )
    }

    suspend fun clearAllFavorites() {
        favoriteDao.deleteAllFavorites()
    }
}

data class FavoriteItem(
    val id: Long = 0,
    val fromUnit: ConversionUnit,
    val toUnit: ConversionUnit,
    val category: UnitCategory,
    val createdAt: Long = System.currentTimeMillis()
)
