package com.example.mangalist.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mangalist.data.model.JikanManga
import com.example.mangalist.data.repository.MangaRemoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SearchViewModel(private val repository: MangaRemoteRepository = MangaRemoteRepository()) : ViewModel() {

    private val _searchState = MutableStateFlow<SearchUiState>(SearchUiState.Idle)
    val searchState: StateFlow<SearchUiState> = _searchState

    fun searchManga(query: String) {
        if (query.isBlank()) return

        viewModelScope.launch {
            _searchState.value = SearchUiState.Loading
            repository.searchManga(query)
                .onSuccess { mangas ->
                    _searchState.value = SearchUiState.Success(mangas)
                }
                .onFailure { error ->
                    _searchState.value = SearchUiState.Error(error.message ?: "Erro desconhecido")
                }
        }
    }
}

sealed class SearchUiState {
    object Idle : SearchUiState()
    object Loading : SearchUiState()
    data class Success(val mangas: List<JikanManga>) : SearchUiState()
    data class Error(val message: String) : SearchUiState()
}
