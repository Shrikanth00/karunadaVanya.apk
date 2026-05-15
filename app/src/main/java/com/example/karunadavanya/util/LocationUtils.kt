package com.example.karunadavanya.util

import kotlin.math.*

/**
 * Utility object for location-based calculations.
 */
object LocationUtils {
    
    /**
     * Calculates the distance between two points in kilometers using the Haversine formula.
     * This is used to determine if a wildlife sighting is within the user's safety radius.
     */
    fun calculateDistance(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val earthRadiusKm = 6371.0
        
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)
        
        val originLatRad = Math.toRadians(lat1)
        val targetLatRad = Math.toRadians(lat2)
        
        val a = sin(dLat / 2).pow(2) +
                sin(dLon / 2).pow(2) * cos(originLatRad) * cos(targetLatRad)
        val c = 2 * atan2(sqrt(a), sqrt(1 - a))
        
        return earthRadiusKm * c
    }

    /**
     * Returns the safety alert radius (in km) based on the animal species.
     * Requirements:
     * - Elephant -> 10 km
     * - Tiger -> 8 km
     * - Leopard -> 5 km
     * - Snake -> 2 km
     */
    fun getAlertRadius(animalType: String): Double {
        return when {
            animalType.contains("Elephant", ignoreCase = true) -> 10.0
            animalType.contains("Tiger", ignoreCase = true) -> 8.0
            animalType.contains("Leopard", ignoreCase = true) -> 5.0
            animalType.contains("Snake", ignoreCase = true) -> 2.0
            else -> 5.0 // Default fallback for other animals
        }
    }
}
