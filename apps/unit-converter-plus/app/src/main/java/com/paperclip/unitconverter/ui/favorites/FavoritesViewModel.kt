package com.paperclip.unitconverter.ui.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.paperclip.unitconverter.data.model.UnitCategory
import com.paperclip.unitconverter.data.repository.FavoriteItem
import com.paperclip.unitconverter.data.repository.FavoritesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val favoritesRepository: FavoritesRepository
) : ViewModel() {

    val favorites = favoritesRepository.getAllFavorites()
        .stateIn(viewModelScope, kotlinx.coroutines.flow.SharingStarted.Lazily, emptyList())

    private val _showClearDialog = MutableStateFlow(false)
    val showClearDialog: StateFlow<Boolean> = _showClearDialog.asStateFlow()

    fun showClearDialog() {
        _showClearDialog.value = true
    }

    fun dismissClearDialog() {
        _showClearDialog.value = false
    }

    fun removeFavorite(item: FavoriteItem) {
        viewModelScope.launch {
            favoritesRepository.removeFavorite(item)
        }
    }

    fun clearAllFavorites() {
        viewModelScope.launch {
            favoritesRepository.clearAllFavorites()
            _showClearDialog.value = false
        }
    }

    fun getFavoritesByCategory(category: UnitCategory) = favoritesRepository.getFavoritesByCategory(category)
}
