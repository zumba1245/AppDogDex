package com.example.dogdex.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_dogs")
data class DogEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val imageUrl: String?,
    val breedGroup: String?
)
