package com.dedoki.mangalist.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dedoki.mangalist.data.model.JikanManga
import com.dedoki.mangalist.data.repository.MangaRemoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException

class SearchViewModel(private val repository: MangaRemoteRepository = MangaRemoteRepository()) : ViewModel() {

    private val _searchState = MutableStateFlow<SearchUiState>(SearchUiState.Idle)
    val searchState: StateFlow<SearchUiState> = _searchState

    fun searchManga(query: String) {
        val trimmedQuery = query.trim()
        
        // A API Jikan exige no mínimo 3 caracteres para o parâmetro 'q'
        if (trimmedQuery.length < 3) {
            _searchState.value = SearchUiState.Error("Digite pelo menos 3 letras para pesquisar.")
            return
        }

        viewModelScope.launch {
            _searchState.value = SearchUiState.Loading
            repository.searchManga(trimmedQuery)
                .onSuccess { mangas ->
                    if (mangas.isEmpty()) {
                        _searchState.value = SearchUiState.Error("Nenhum mangá encontrado.")
                    } else {
                        _searchState.value = SearchUiState.Success(mangas)
                    }
                }
                .onFailure { error ->
                    val msg = when {
                        error is HttpException && error.code() == 400 -> "Busca muito curta (mínimo 3 letras)."
                        error is HttpException && error.code() == 429 -> "Muitas buscas seguidas. Aguarde um pouco."
                        else -> "Erro na busca. Verifique sua conexão."
                    }
                    _searchState.value = SearchUiState.Error(msg)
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
