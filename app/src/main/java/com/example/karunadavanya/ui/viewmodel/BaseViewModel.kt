package com.example.karunadavanya.ui.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Base ViewModel for Karunada-Vanya.
 * Provides a foundation for handling common UI state patterns.
 */
abstract class BaseViewModel : ViewModel() {
    // Shared logic for all ViewModels can be placed here
    // e.g., common analytics logging, shared navigation events, etc.
}
