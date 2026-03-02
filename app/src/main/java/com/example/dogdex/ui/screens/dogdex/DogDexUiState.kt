package com.example.dogdex.ui.screens.dogdex

import com.example.dogdex.domain.model.DogItem

sealed interface DogDexUiState {
    data object Loading : DogDexUiState
    data class Success(val dogList: List<DogItem>) : DogDexUiState
    data class Error(val message: String) : DogDexUiState
}
