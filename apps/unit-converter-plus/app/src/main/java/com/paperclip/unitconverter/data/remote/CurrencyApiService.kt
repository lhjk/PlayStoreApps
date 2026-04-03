package com.paperclip.unitconverter.data.remote

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface CurrencyApiService {

    @GET("latest.json")
    suspend fun getLatestRates(
        @Query("app_id") appId: String = OPEN_EXCHANGE_RATES_APP_ID
    ): Response<ExchangeRateResponse>

    companion object {
        const val BASE_URL = "https://open.er-api.com/v6/"
        const val OPEN_EXCHANGE_RATES_APP_ID = "demo" // Users should replace with their own
    }
}

data class ExchangeRateResponse(
    val result: String,
    val base_code: String,
    val conversion_rates: Map<String, Double>,
    val time_last_update_unix: Long
)
