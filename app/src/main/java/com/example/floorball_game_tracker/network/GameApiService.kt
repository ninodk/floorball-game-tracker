package com.example.floorball_game_tracker.network

import com.jakewharton.retrofit2.adapter.kotlin.coroutines.CoroutineCallAdapterFactory
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.Deferred
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET
import retrofit2.http.Headers

interface GameApiService {

    @Headers("x-rapidapi-key: 0f6e07b444msh08b37169106220dp16a92ajsn61227b6a18b3")

    @GET("games/?league=1&season=2020&timezone=UTC")
    fun getGames(): Deferred<ApiGameContainer>

    companion object {
        private const val BASE_URL = "https://api-hockey.p.rapidapi.com/"

        /**
         * Op het moment dat we voor de eerste keer INSTANCE gaan opvragen, gaat de Getter opvragen van het lazy object
         * Pas op dat moment gaat de retrofit service ingang schieten
         */
        val INSTANCE: GameApiService by lazy {
            createRetrofitService()
        }
        private fun createRetrofitService(): GameApiService {
            val logger = HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BASIC
            }
            val client = OkHttpClient.Builder()
                .addInterceptor(logger)
                .build()
            val moshi = Moshi.Builder()
                .add(KotlinJsonAdapterFactory())
                .build()

            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(client)
                .addConverterFactory(MoshiConverterFactory.create(moshi))
                .addCallAdapterFactory(CoroutineCallAdapterFactory())
                .build()
                .create(GameApiService::class.java)
        }
    }
}
