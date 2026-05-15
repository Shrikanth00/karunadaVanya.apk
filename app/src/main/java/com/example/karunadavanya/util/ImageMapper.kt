package com.example.karunadavanya.util

/**
 * Utility to map animal types to their respective high-quality verified wildlife images.
 */
object ImageMapper {
    private val imageMap = mapOf(
        "Bengal Tiger" to "https://images.unsplash.com/photo-1549366021-9f761d040a94",
        "Asian Elephant" to "https://images.unsplash.com/photo-1557050543-4d5f4e07ef46",
        "Indian Leopard" to "https://images.unsplash.com/photo-1526336024174-e58f5cdd8e13",
        "Black Panther" to "https://images.unsplash.com/photo-1517849845537-4d257902454a",
        "Sloth Bear" to "https://images.unsplash.com/photo-1581491395931-1310294d3865",
        "Snake" to "https://images.unsplash.com/photo-1531386151447-fd76ad50012f",
        "Other" to "https://images.unsplash.com/photo-1547407139-3c921a66005c"
    )

    fun getImageUrl(animalType: String): String {
        // Fallback for variations in naming
        return when {
            animalType.contains("Tiger", ignoreCase = true) -> imageMap["Bengal Tiger"]
            animalType.contains("Elephant", ignoreCase = true) -> imageMap["Asian Elephant"]
            animalType.contains("Leopard", ignoreCase = true) -> imageMap["Indian Leopard"]
            animalType.contains("Panther", ignoreCase = true) -> imageMap["Black Panther"]
            animalType.contains("Bear", ignoreCase = true) -> imageMap["Sloth Bear"]
            animalType.contains("Snake", ignoreCase = true) -> imageMap["Snake"]
            else -> imageMap["Other"]
        } ?: imageMap["Other"]!!
    }
}
