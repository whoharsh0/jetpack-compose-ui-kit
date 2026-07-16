package com.composecraft.core.network

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

/**
 * Drop-in Retrofit factory. Copy, set base URL, create your API interface.
 *
 * ```
 * val api = RetrofitClient.create<MyApi>("https://api.example.com/")
 * ```
 */
object RetrofitClient {
    private const val TIMEOUT_SECONDS = 30L

    fun okHttpClient(debugLogging: Boolean = false): OkHttpClient {
        val builder = OkHttpClient.Builder()
            .connectTimeout(TIMEOUT_SECONDS, TimeUnit.SECONDS)
            .readTimeout(TIMEOUT_SECONDS, TimeUnit.SECONDS)
            .writeTimeout(TIMEOUT_SECONDS, TimeUnit.SECONDS)

        if (debugLogging) {
            val logging = HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            }
            builder.addInterceptor(logging)
        }
        return builder.build()
    }

    inline fun <reified T> create(
        baseUrl: String,
        debugLogging: Boolean = false,
    ): T {
        require(baseUrl.endsWith("/")) { "baseUrl must end with /" }
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(okHttpClient(debugLogging))
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(T::class.java)
    }
}
