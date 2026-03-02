package com.example.dogdex.ui.screens.favorites

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.dogdex.data.local.DogDatabase
import com.example.dogdex.domain.model.DogItem
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class FavoritesViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = DogDatabase.getDatabase(application).dogDao()

    val favoriteDogs: StateFlow<List<DogItem>> = dao.getAllFavorites()
        .map { entities ->
            entities.map { entity ->
                DogItem(
                    id = entity.id,
                    name = entity.name,
                    imageUrl = entity.imageUrl,
                    breedGroup = entity.breedGroup
                )
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
}
