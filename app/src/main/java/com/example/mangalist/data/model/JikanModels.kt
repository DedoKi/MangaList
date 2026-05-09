package com.example.mangalist.data.model

import com.google.gson.annotations.SerializedName

data class MangaResponse(
    val data: List<JikanManga>
)

data class JikanManga(
    @SerializedName("mal_id") val malId: Int,
    val title: String,
    val synopsis: String?,
    val images: JikanImages,
    val score: Double?,
    val status: String?
)

data class JikanImages(
    val jpg: JikanImageDetails
)

data class JikanImageDetails(
    @SerializedName("image_url") val imageUrl: String,
    @SerializedName("large_image_url") val largeImageUrl: String
)
