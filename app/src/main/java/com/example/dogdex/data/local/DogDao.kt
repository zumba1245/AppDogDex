package com.example.dogdex.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface DogDao {
    @Query("SELECT * FROM favorite_dogs")
    fun getAllFavorites(): Flow<List<DogEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(dog: DogEntity)

    @Delete
    suspend fun deleteFavorite(dog: DogEntity)

    @Query("SELECT EXISTS(SELECT * FROM favorite_dogs WHERE id = :id)")
    suspend fun isFavorite(id: Int): Boolean
}
