package com.paperclip.unitconverter.data.repository

import com.paperclip.unitconverter.data.local.dao.FavoriteConversionDao
import com.paperclip.unitconverter.data.local.entity.FavoriteConversionEntity
import com.paperclip.unitconverter.data.model.ConversionUnit
import com.paperclip.unitconverter.data.model.UnitCategory
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

class FavoritesRepositoryTest {

    private lateinit var favoriteDao: FavoriteConversionDao
    private lateinit var repository: FavoritesRepository

    @Before
    fun setup() {
        favoriteDao = mock()
        repository = FavoritesRepository(favoriteDao)
    }

    @Test
    fun `isFavorite returns true when favorite exists`() = runTest {
        whenever(favoriteDao.isFavorite("m", "ft")).thenReturn(true)

        val result = repository.isFavorite(ConversionUnit.Meter, ConversionUnit.Foot)
        assertTrue(result)
    }

    @Test
    fun `isFavorite returns false when favorite does not exist`() = runTest {
        whenever(favoriteDao.isFavorite("m", "ft")).thenReturn(false)

        val result = repository.isFavorite(ConversionUnit.Meter, ConversionUnit.Foot)
        assertFalse(result)
    }

    @Test
    fun `addFavorite inserts entity with correct values`() = runTest {
        repository.addFavorite(ConversionUnit.Meter, ConversionUnit.Foot)

        verify(favoriteDao).insertFavorite(
            FavoriteConversionEntity(
                fromUnitId = "m",
                toUnitId = "ft",
                categoryId = "length"
            )
        )
    }

    @Test
    fun `removeFavorite deletes entity with correct values`() = runTest {
        repository.removeFavorite(ConversionUnit.Meter, ConversionUnit.Foot)

        verify(favoriteDao).deleteFavorite("m", "ft")
    }

    @Test
    fun `clearAllFavorites calls dao deleteAll`() = runTest {
        repository.clearAllFavorites()
        verify(favoriteDao).deleteAllFavorites()
    }

    @Test
    fun `getAllFavorites maps entities to FavoriteItems`() = runTest {
        val entities = listOf(
            FavoriteConversionEntity(
                id = 1,
                fromUnitId = "m",
                toUnitId = "ft",
                categoryId = "length"
            ),
            FavoriteConversionEntity(
                id = 2,
                fromUnitId = "kg",
                toUnitId = "lb",
                categoryId = "weight"
            )
        )
        whenever(favoriteDao.getAllFavorites()).thenReturn(flowOf(entities))

        val favorites = repository.getAllFavorites().first()

        assertEquals(2, favorites.size)
        assertEquals(ConversionUnit.Meter, favorites[0].fromUnit)
        assertEquals(ConversionUnit.Foot, favorites[0].toUnit)
        assertEquals(UnitCategory.LENGTH, favorites[0].category)
        assertEquals(ConversionUnit.Kilogram, favorites[1].fromUnit)
        assertEquals(ConversionUnit.Pound, favorites[1].toUnit)
        assertEquals(UnitCategory.WEIGHT, favorites[1].category)
    }
}
