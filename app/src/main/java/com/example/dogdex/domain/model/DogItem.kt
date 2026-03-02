package com.example.dogdex.domain.model

data class DogItem(
    val id: Int,
    val name: String,
    val imageUrl: String?,
    val breedGroup: String?,
    val temperament: String? = null
)
