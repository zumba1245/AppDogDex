package com.example.dogdex.domain.model

data class DogDetail(
    val id: Int,
    val name: String,
    val temperament: String,
    val origin: String,
    val lifeSpan: String,
    val weight: String,
    val height: String,
    val imageUrl: String?,
    val breedGroup: String? = null,
    val stats: List<DogStat> = emptyList()
)

data class DogStat(
    val name: String,
    val value: Int
)
