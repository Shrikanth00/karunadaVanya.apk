package com.example.karunadavanya.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.karunadavanya.data.repository.WildlifeRepository
import com.example.karunadavanya.data.repository.WildlifeRepositoryImpl
import com.example.karunadavanya.ui.state.WildlifeUiState
import com.example.karunadavanya.util.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for the Wildlife Wiki and Details.
 * Handles category filtering and search logic at the repository level.
 */
class WildlifeViewModel(
    private val repository: WildlifeRepository = WildlifeRepositoryImpl()
) : ViewModel() {

    private val _uiState = MutableStateFlow<WildlifeUiState>(WildlifeUiState.Loading)
    val uiState: StateFlow<WildlifeUiState> = _uiState.asStateFlow()

    init {
        fetchWildlife()
    }

    fun fetchWildlife(category: String = "All") {
        viewModelScope.launch {
            repository.getWildlifeByCategory(category).collect { resource ->
                _uiState.value = when (resource) {
                    is Resource.Loading -> WildlifeUiState.Loading
                    is Resource.Success -> WildlifeUiState.Success(resource.data)
                    is Resource.Error -> WildlifeUiState.Error(resource.message)
                }
            }
        }
    }

    fun toggleFavorite(animalId: Int) {
        viewModelScope.launch {
            repository.toggleFavorite(animalId)
        }
    }
}
