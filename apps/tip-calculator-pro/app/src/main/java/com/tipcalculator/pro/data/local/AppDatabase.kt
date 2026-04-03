package com.tipcalculator.pro.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.tipcalculator.pro.data.local.entity.CalculationHistoryEntity

@Database(
    entities = [CalculationHistoryEntity::class],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun calculationHistoryDao(): CalculationHistoryDao
}