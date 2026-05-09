package com.example.mangalist.data.repository

import com.example.mangalist.data.api.MangaApiService
import com.example.mangalist.data.model.JikanManga
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MangaRemoteRepository(
    private val apiService: MangaApiService = Retrofit.Builder()
        .baseUrl(MangaApiService.BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(MangaApiService::class.java)
) {
    suspend fun searchManga(query: String): Result<List<JikanManga>> {
        return try {
            val response = apiService.searchManga(query)
            Result.success(response.data)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
