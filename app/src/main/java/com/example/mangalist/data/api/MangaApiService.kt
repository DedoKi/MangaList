package com.example.mangalist.data.api

import com.example.mangalist.data.model.MangaResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface MangaApiService {
    @GET("manga")
    suspend fun searchManga(
        @Query("q") query: String
    ): MangaResponse

    companion object {
        const val BASE_URL = "https://api.jikan.moe/v4/"
    }
}
