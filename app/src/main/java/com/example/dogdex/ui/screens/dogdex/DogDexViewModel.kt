package com.example.dogdex.ui.screens.dogdex

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dogdex.data.repository.DogRepository
import com.example.dogdex.domain.model.DogItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DogDexViewModel : ViewModel() {
    private val repository = DogRepository()
    
    private val _uiState = MutableStateFlow<DogDexUiState>(DogDexUiState.Loading)
    val uiState: StateFlow<DogDexUiState> = _uiState

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _currentPage = MutableStateFlow(0)
    val currentPage: StateFlow<Int> = _currentPage

    init {
        loadDogs()
    }

    fun loadDogs() {
        viewModelScope.launch {
            _uiState.value = DogDexUiState.Loading
            try {
                // Si hay búsqueda, traemos más para filtrar localmente, si no, traemos la página
                if (_searchQuery.value.isNotBlank()) {
                    val all = repository.getDogList(page = 0, limit = 200)
                    filterDogs(all, _searchQuery.value)
                } else {
                    val pageDogs = repository.getDogList(page = _currentPage.value)
                    _uiState.value = DogDexUiState.Success(pageDogs)
                }
            } catch (e: Exception) {
                _uiState.value = DogDexUiState.Error(e.message ?: "Error al cargar")
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        loadDogs() // Recargamos para buscar en un set más amplio o volver a la página
    }

    fun onPageChange(page: Int) {
        _currentPage.value = page
        _searchQuery.value = "" // Limpiamos búsqueda al cambiar página
        loadDogs()
    }

    private fun filterDogs(list: List<DogItem>, query: String) {
        val filtered = list.filter { dog ->
            dog.name.contains(query, ignoreCase = true) ||
            (dog.breedGroup?.contains(query, ignoreCase = true) ?: false) ||
            (dog.temperament?.contains(query, ignoreCase = true) ?: false) ||
            dog.id.toString().contains(query)
        }
        _uiState.value = DogDexUiState.Success(filtered)
    }
}
