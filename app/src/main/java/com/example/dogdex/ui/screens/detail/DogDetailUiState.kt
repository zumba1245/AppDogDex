package com.example.dogdex.ui.screens.detail

import com.example.dogdex.domain.model.DogDetail

sealed interface DogDetailUiState {
    data object Loading : DogDetailUiState
    data class Success(val dog: DogDetail) : DogDetailUiState
    data class Error(val message: String) : DogDetailUiState
}
