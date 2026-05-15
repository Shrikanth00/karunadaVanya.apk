package com.example.karunadavanya.ui.state

import com.example.karunadavanya.Alert

/**
 * Representing the UI State for the Alerts screen.
 */
sealed class AlertsUiState {
    object Loading : AlertsUiState()
    data class Success(val alerts: List<Alert>) : AlertsUiState()
    data class Error(val message: String) : AlertsUiState()
}
