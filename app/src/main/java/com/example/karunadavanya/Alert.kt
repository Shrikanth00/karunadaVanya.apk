package com.example.karunadavanya

import android.content.Context
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.PropertyName
import java.util.Date

enum class AlertPriority {
    LOW, MEDIUM, HIGH
}

data class Alert(
    @DocumentId
    val id: String = "",
    
    val animalType: String = "",
    
    // This matches the "Location" field in your Firestore screenshot
    @get:PropertyName("Location")
    @set:PropertyName("Location")
    var location: String = "",
    
    val timestamp: Date = Date(),
    val description: String = "",
    val priority: AlertPriority = AlertPriority.MEDIUM,
    val imageUrl: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0
)

// Extension to format timestamp for UI
fun Alert.getFormattedTime(context: Context): String {
    val diff = System.currentTimeMillis() - timestamp.time
    return when {
        diff < 0 -> context.getString(R.string.time_just_now)
        diff < 60000 -> context.getString(R.string.time_just_now)
        diff < 3600000 -> context.getString(R.string.time_mins_ago, diff / 60000)
        diff < 86400000 -> context.getString(R.string.time_hours_ago, diff / 3600000)
        else -> context.getString(R.string.time_days_ago, diff / 86400000)
    }
}
