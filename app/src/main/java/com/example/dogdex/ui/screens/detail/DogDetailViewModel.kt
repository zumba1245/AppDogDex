package com.example.dogdex.ui.screens.detail

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.dogdex.data.local.DogDatabase
import com.example.dogdex.data.local.DogEntity
import com.example.dogdex.data.repository.DogRepository
import com.example.dogdex.domain.model.DogDetail
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DogDetailViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = DogRepository()
    private val dao = DogDatabase.getDatabase(application).dogDao()

    private val _uiState = MutableStateFlow<DogDetailUiState>(DogDetailUiState.Loading)
    val uiState: StateFlow<DogDetailUiState> = _uiState

    private val _isFavorite = MutableStateFlow(false)
    val isFavorite: StateFlow<Boolean> = _isFavorite

    fun loadDog(id: Int) {
        viewModelScope.launch {
            _uiState.value = DogDetailUiState.Loading
            try {
                val detail = repository.getDogDetail(id)
                _uiState.value = DogDetailUiState.Success(detail)
                _isFavorite.value = dao.isFavorite(id)
            } catch (e: Exception) {
                _uiState.value = DogDetailUiState.Error(e.message ?: "Error al cargar detalle")
            }
        }
    }

    fun toggleFavorite(dog: DogDetail) {
        viewModelScope.launch {
            val entity = DogEntity(
                id = dog.id,
                name = dog.name,
                imageUrl = dog.imageUrl,
                breedGroup = dog.breedGroup
            )
            if (_isFavorite.value) {
                dao.deleteFavorite(entity)
            } else {
                dao.insertFavorite(entity)
            }
            _isFavorite.value = !_isFavorite.value
        }
    }
}
