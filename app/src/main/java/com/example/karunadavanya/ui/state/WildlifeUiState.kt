package com.example.karunadavanya.ui.state

import com.example.karunadavanya.Wildlife

/**
 * Representing the UI State for Wildlife related screens.
 */
sealed class WildlifeUiState {
    object Loading : WildlifeUiState()
    data class Success(val animals: List<Wildlife>) : WildlifeUiState()
    data class Error(val message: String) : WildlifeUiState()
}
