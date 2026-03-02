package com.example.dogdex.data.remote.dto

import com.google.gson.annotations.SerializedName

data class DogDto(
    val id: Int,
    val name: String,
    val temperament: String?,
    val origin: String?,

    @SerializedName("breed_group")
    val breedGroup: String?,

    @SerializedName("life_span")
    val lifeSpan: String?,

    val weight: WeightDto,
    val height: HeightDto,

    val image: ImageDto?
)

data class WeightDto(
    val metric: String
)

data class HeightDto(
    val metric: String
)

data class ImageDto(
    val url: String?
)
