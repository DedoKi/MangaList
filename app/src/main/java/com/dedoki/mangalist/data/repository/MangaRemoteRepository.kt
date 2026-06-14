package com.dedoki.mangalist.data.repository

import com.dedoki.mangalist.data.api.MangaApiService
import com.dedoki.mangalist.data.model.JikanManga
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MangaRemoteRepository {
    private val apiService: MangaApiService = Retrofit.Builder()
        .baseUrl(MangaApiService.BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(MangaApiService::class.java)

    suspend fun searchManga(query: String): Result<List<JikanManga>> {
        return try {
            val response = apiService.searchManga(query)
            Result.success(response.data)
        } catch (e: Exception) {
            // Retorna a exceção original para ser tratada no ViewModel
            Result.failure(e)
        }
    }
}
