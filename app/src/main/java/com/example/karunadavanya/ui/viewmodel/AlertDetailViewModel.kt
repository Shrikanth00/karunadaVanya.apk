package com.example.karunadavanya.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.karunadavanya.Alert
import com.example.karunadavanya.data.repository.AlertsRepository
import com.example.karunadavanya.data.repository.AlertsRepositoryImpl
import com.example.karunadavanya.util.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AlertDetailViewModel(
    private val repository: AlertsRepository = AlertsRepositoryImpl()
) : ViewModel() {

    private val _alertState = MutableStateFlow<Resource<Alert>>(Resource.Loading)
    val alertState: StateFlow<Resource<Alert>> = _alertState

    fun fetchAlert(id: String) {
        viewModelScope.launch {
            repository.getAlertById(id).collect { resource ->
                _alertState.value = resource
            }
        }
    }
}
