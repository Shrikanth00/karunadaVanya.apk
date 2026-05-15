package com.example.karunadavanya.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.karunadavanya.data.repository.AlertsRepository
import com.example.karunadavanya.data.repository.AlertsRepositoryImpl
import com.example.karunadavanya.ui.state.AlertsUiState
import com.example.karunadavanya.util.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for the Home Screen.
 * Prepares the foundation for fetching featured content and critical alerts.
 */
class HomeViewModel(
    private val alertsRepository: AlertsRepository = AlertsRepositoryImpl()
) : ViewModel() {

    private val _criticalAlertsState = MutableStateFlow<AlertsUiState>(AlertsUiState.Loading)
    val criticalAlertsState: StateFlow<AlertsUiState> = _criticalAlertsState.asStateFlow()

    init {
        loadCriticalAlerts()
    }

    private fun loadCriticalAlerts() {
        viewModelScope.launch {
            alertsRepository.getAlerts().collect { resource ->
                when (resource) {
                    is Resource.Loading -> {
                        _criticalAlertsState.value = AlertsUiState.Loading
                    }
                    is Resource.Success -> {
                        // For Home, we might only want high priority alerts
                        _criticalAlertsState.value = AlertsUiState.Success(resource.data)
                    }
                    is Resource.Error -> {
                        _criticalAlertsState.value = AlertsUiState.Error(resource.message)
                    }
                }
            }
        }
    }
}
