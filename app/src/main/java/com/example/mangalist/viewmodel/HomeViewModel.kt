package com.example.mangalist.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mangalist.model.Manga
import com.example.mangalist.repository.MangaRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HomeViewModel(private val repository: MangaRepository = MangaRepository()) : ViewModel() {

    val mangas: StateFlow<List<Manga>> = repository.getMangas()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addManga(title: String, author: String) {
        viewModelScope.launch {
            repository.addManga(Manga(title = title, author = author))
        }
    }

    fun deleteManga(mangaId: String) {
        viewModelScope.launch {
            repository.deleteManga(mangaId)
        }
    }
}
