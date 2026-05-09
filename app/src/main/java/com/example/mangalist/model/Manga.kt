package com.example.mangalist.model

data class Manga(
    val id: String = "",
    val title: String = "",
    val author: String = "",
    val description: String = "",
    val imageUrl: String = "",
    val rating: Double = 0.0
)
