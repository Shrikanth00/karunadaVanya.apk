package com.example.karunadavanya.ui.viewmodel

import android.location.Location
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.karunadavanya.Alert
import com.example.karunadavanya.data.repository.AlertsRepository
import com.example.karunadavanya.data.repository.AlertsRepositoryImpl
import com.example.karunadavanya.ui.state.AlertsUiState
import com.example.karunadavanya.util.LocationUtils
import com.example.karunadavanya.util.Resource
import com.example.karunadavanya.util.WildlifeAssets
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

/**
 * ViewModel responsible for managing wildlife alerts and filtering them by user proximity,
 * expiry time, and valid wildlife image availability.
 */
class AlertsViewModel(
    private val repository: AlertsRepository = AlertsRepositoryImpl()
) : ViewModel() {

    private val _userLocation = MutableStateFlow<Location?>(null)
    private val _rawAlerts = MutableStateFlow<List<Alert>>(emptyList())
    private val _isLoading = MutableStateFlow(true)
    private val _errorMessage = MutableStateFlow<String?>(null)

    // Expiry threshold: 6 hours in milliseconds
    private val EXPIRY_DURATION_MS = 6 * 60 * 60 * 1000L

    // Exposed filtered UI State using proximity, 6-hour expiry, and image validation logic
    val uiState: StateFlow<AlertsUiState> = combine(
        _rawAlerts, _userLocation, _isLoading, _errorMessage
    ) { alerts, location, loading, error ->
        when {
            error != null -> AlertsUiState.Error(error)
            loading -> AlertsUiState.Loading
            else -> {
                val currentTime = System.currentTimeMillis()
                
                val filtered = alerts.filter { alert ->
                    // 1. Expiry Filtering: Check if alert is older than 6 hours
                    val isExpired = (currentTime - alert.timestamp.time) > EXPIRY_DURATION_MS
                    if (isExpired) return@filter false

                    // 2. Image Validation: DO NOT show alerts for animals without verified images
                    val hasValidImage = WildlifeAssets.getImageUrl(alert.animalType) != null
                    if (!hasValidImage) return@filter false

                    // 3. Proximity Filtering (if location is available)
                    if (location != null) {
                        val distance = LocationUtils.calculateDistance(
                            location.latitude, location.longitude,
                            alert.latitude, alert.longitude
                        )
                        val radius = LocationUtils.getAlertRadius(alert.animalType)
                        distance <= radius
                    } else {
                        true // Show non-expired, valid-image alerts if location is unknown
                    }
                }
                AlertsUiState.Success(filtered)
            }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = AlertsUiState.Loading
    )

    init {
        fetchAlerts()
    }

    /**
     * Updates the user's current location to trigger re-filtering of alerts.
     */
    fun updateLocation(location: Location?) {
        _userLocation.value = location
    }

    private fun fetchAlerts() {
        viewModelScope.launch {
            repository.getAlerts().collect { resource ->
                when (resource) {
                    is Resource.Loading -> _isLoading.value = true
                    is Resource.Success -> {
                        _isLoading.value = false
                        _rawAlerts.value = resource.data
                        _errorMessage.value = null
                    }
                    is Resource.Error -> {
                        _isLoading.value = false
                        _errorMessage.value = resource.message
                    }
                }
            }
        }
    }

    /**
     * Reports a new sighting with the current coordinates.
     */
    fun reportNewAlert(type: String, location: String, note: String, lat: Double, lon: Double) {
        viewModelScope.launch {
            repository.reportAlert(type, location, note, lat, lon)
        }
    }
}
