package com.paperclip.unitconverter.data.repository

import com.paperclip.unitconverter.data.local.dao.CurrencyRateDao
import com.paperclip.unitconverter.data.local.entity.CurrencyRateEntity
import com.paperclip.unitconverter.data.remote.CurrencyApiService
import com.paperclip.unitconverter.data.remote.ExchangeRateResponse
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import retrofit2.Response
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CurrencyRepository @Inject constructor(
    private val currencyRateDao: CurrencyRateDao,
    private val apiService: CurrencyApiService
) {
    companion object {
        private val UPDATE_INTERVAL_MS = TimeUnit.HOURS.toMillis(1)

        val COMMON_CURRENCIES = listOf(
            "USD" to "US Dollar",
            "EUR" to "Euro",
            "GBP" to "British Pound",
            "JPY" to "Japanese Yen",
            "AUD" to "Australian Dollar",
            "CAD" to "Canadian Dollar",
            "CHF" to "Swiss Franc",
            "CNY" to "Chinese Yuan",
            "INR" to "Indian Rupee",
            "KRW" to "South Korean Won"
        )
    }

    fun getAllRates(): Flow<Map<String, Double>> {
        return currencyRateDao.getAllRates().map { entities ->
            entities.associate { it.currencyCode to it.rate }
        }
    }

    fun getLastUpdateTime(): Flow<Long?> {
        return currencyRateDao.getAllRates().map { entities ->
            entities.maxOfOrNull { it.lastUpdated }
        }
    }

    suspend fun shouldUpdateRates(): Boolean {
        val count = currencyRateDao.getRateCount()
        if (count == 0) return true

        val lastUpdate = currencyRateDao.getLastUpdateTime() ?: return true
        return System.currentTimeMillis() - lastUpdate > UPDATE_INTERVAL_MS
    }

    suspend fun updateRates(): Result<Unit> {
        return try {
            val response: Response<ExchangeRateResponse> = apiService.getLatestRates()
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null && body.result == "success") {
                    val entities = body.conversion_rates.map { (code, rate) ->
                        CurrencyRateEntity(
                            currencyCode = code,
                            rate = rate,
                            baseCurrency = body.base_code,
                            lastUpdated = body.time_last_update_unix * 1000
                        )
                    }
                    currencyRateDao.insertRates(entities)
                    Result.success(Unit)
                } else {
                    Result.failure(Exception("Invalid response"))
                }
            } else {
                Result.failure(Exception("HTTP ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun isOffline(): Flow<Boolean> {
        return currencyRateDao.getAllRates().map { it.isEmpty() }
    }
}
