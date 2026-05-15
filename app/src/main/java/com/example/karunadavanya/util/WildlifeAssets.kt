package com.example.karunadavanya.util

import androidx.annotation.RawRes
import com.example.karunadavanya.R

/**
 * Centralized mapping for verified wildlife assets.
 * Removed "Black Panther" and "Bird" as per user request to avoid wrong image mapping.
 */
object WildlifeAssets {

    private val imageMap = mapOf(
        "Tiger" to "https://images.unsplash.com/photo-1549366021-9f761d040a94?auto=format&fit=crop&w=1200&q=80",
        "Elephant" to "https://images.unsplash.com/photo-1557050543-4d5f4e07ef46?auto=format&fit=crop&w=1200&q=80",
        "Leopard" to "https://images.unsplash.com/photo-1456926631375-92c8ce872def?auto=format&fit=crop&w=1200&q=80",
        "Snake" to "https://images.unsplash.com/photo-1531386151447-fd76ad50012f?auto=format&fit=crop&w=1200&q=80",
        "Bear" to "https://images.unsplash.com/photo-1581491395931-1310294d3865?auto=format&fit=crop&w=1200&q=80"
    )

    /**
     * Returns a high-quality verified wildlife image URL.
     * Returns null for removed/unverified animals, which automatically hides their cards.
     */
    fun getImageUrl(animalType: String): String? {
        val type = animalType.trim()
        return when {
            type.contains("Tiger", ignoreCase = true) -> imageMap["Tiger"]
            type.contains("Elephant", ignoreCase = true) -> imageMap["Elephant"]
            type.contains("Leopard", ignoreCase = true) -> imageMap["Leopard"]
            type.contains("Snake", ignoreCase = true) || type.contains("Cobra", ignoreCase = true) -> imageMap["Snake"]
            type.contains("Bear", ignoreCase = true) -> imageMap["Bear"]
            else -> null 
        }
    }

    @RawRes
    fun getSoundRes(animalType: String): Int {
        val type = animalType.trim()
        return when {
            type.contains("Tiger", ignoreCase = true) -> R.raw.tiger
            type.contains("Elephant", ignoreCase = true) -> R.raw.elephant
            type.contains("Leopard", ignoreCase = true) -> R.raw.leopard
            type.contains("Snake", ignoreCase = true) -> R.raw.snake
            else -> R.raw.birds // Fallback sound
        }
    }
}
