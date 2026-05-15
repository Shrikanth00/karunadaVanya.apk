package com.example.karunadavanya.data.repository

import com.example.karunadavanya.Alert
import com.example.karunadavanya.AlertPriority
import com.example.karunadavanya.util.Resource
import com.example.karunadavanya.util.WildlifeAssets
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import java.util.Date

/**
 * Real-time implementation of AlertsRepository using Firebase Firestore.
 */
class AlertsRepositoryImpl : AlertsRepository {

    private val firestore = FirebaseFirestore.getInstance()
    private val alertsCollection = firestore.collection("alerts")

    override fun getAlerts(): Flow<Resource<List<Alert>>> = callbackFlow {
        trySend(Resource.Loading)

        val subscription = alertsCollection
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(Resource.Error("Failed to fetch real-time alerts: ${error.message}"))
                    return@addSnapshotListener
                }

                if (snapshot != null) {
                    val alerts = snapshot.toObjects(Alert::class.java)
                    trySend(Resource.Success(alerts))
                }
            }

        awaitClose { subscription.remove() }
    }

    override fun getAlertById(id: String): Flow<Resource<Alert>> = callbackFlow {
        trySend(Resource.Loading)
        val subscription = alertsCollection.document(id).addSnapshotListener { snapshot, error ->
            if (error != null) {
                trySend(Resource.Error("Failed to fetch alert: ${error.message}"))
                return@addSnapshotListener
            }
            if (snapshot != null && snapshot.exists()) {
                val alert = snapshot.toObject(Alert::class.java)
                if (alert != null) {
                    trySend(Resource.Success(alert))
                } else {
                    trySend(Resource.Error("Alert not found"))
                }
            } else {
                trySend(Resource.Error("Alert does not exist"))
            }
        }
        awaitClose { subscription.remove() }
    }

    override suspend fun reportAlert(
        animalType: String,
        location: String,
        description: String,
        lat: Double,
        lon: Double
    ): Resource<Unit> {
        return try {
            val id = alertsCollection.document().id
            val newAlert = Alert(
                id = id,
                animalType = animalType,
                location = location,
                description = description,
                timestamp = Date(),
                priority = AlertPriority.HIGH, 
                imageUrl = "", // URLs are deprecated, UI uses animalType mapping
                latitude = lat,
                longitude = lon
            )
            alertsCollection.document(id).set(newAlert).await()
            Resource.Success(Unit)
        } catch (e: Exception) {
            Resource.Error("Error reporting alert: ${e.message}")
        }
    }
}
