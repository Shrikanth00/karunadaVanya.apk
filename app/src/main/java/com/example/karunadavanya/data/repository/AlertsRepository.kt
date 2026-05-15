package com.example.karunadavanya.data.repository

import com.example.karunadavanya.Alert
import com.example.karunadavanya.util.Resource
import kotlinx.coroutines.flow.Flow

/**
 * Interface defining the contract for Alert data operations.
 */
interface AlertsRepository {
    fun getAlerts(): Flow<Resource<List<Alert>>>
    fun getAlertById(id: String): Flow<Resource<Alert>>
    suspend fun reportAlert(
        animalType: String, 
        location: String, 
        description: String,
        lat: Double = 0.0,
        lon: Double = 0.0
    ): Resource<Unit>
}
