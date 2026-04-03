package com.paperclip.unitconverter.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.paperclip.unitconverter.data.local.entity.CurrencyRateEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CurrencyRateDao {

    @Query("SELECT * FROM currency_rates")
    fun getAllRates(): Flow<List<CurrencyRateEntity>>

    @Query("SELECT * FROM currency_rates WHERE currencyCode = :code")
    suspend fun getRate(code: String): CurrencyRateEntity?

    @Query("SELECT * FROM currency_rates WHERE currencyCode = :code")
    fun getRateFlow(code: String): Flow<CurrencyRateEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRates(rates: List<CurrencyRateEntity>)

    @Query("SELECT MAX(lastUpdated) FROM currency_rates")
    suspend fun getLastUpdateTime(): Long?

    @Query("SELECT COUNT(*) FROM currency_rates")
    suspend fun getRateCount(): Int

    @Query("DELETE FROM currency_rates")
    suspend fun deleteAllRates()
}
