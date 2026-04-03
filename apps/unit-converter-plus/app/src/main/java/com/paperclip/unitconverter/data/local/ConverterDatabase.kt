package com.paperclip.unitconverter.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.paperclip.unitconverter.data.local.dao.CurrencyRateDao
import com.paperclip.unitconverter.data.local.dao.FavoriteConversionDao
import com.paperclip.unitconverter.data.local.entity.CurrencyRateEntity
import com.paperclip.unitconverter.data.local.entity.FavoriteConversionEntity

@Database(
    entities = [FavoriteConversionEntity::class, CurrencyRateEntity::class],
    version = 1,
    exportSchema = false
)
abstract class ConverterDatabase : RoomDatabase() {

    abstract fun favoriteConversionDao(): FavoriteConversionDao
    abstract fun currencyRateDao(): CurrencyRateDao

    companion object {
        private const val DATABASE_NAME = "converter_database"

        @Volatile
        private var instance: ConverterDatabase? = null

        fun getInstance(context: Context): ConverterDatabase {
            return instance ?: synchronized(this) {
                instance ?: buildDatabase(context).also { instance = it }
            }
        }

        private fun buildDatabase(context: Context): ConverterDatabase {
            return Room.databaseBuilder(
                context.applicationContext,
                ConverterDatabase::class.java,
                DATABASE_NAME
            ).build()
        }
    }
}
