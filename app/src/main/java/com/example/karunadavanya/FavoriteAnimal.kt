package com.example.karunadavanya

import com.example.karunadavanya.util.WildlifeAssets

data class FavoriteAnimal(
    val id: Int,
    val name: String,
    val description: String,
    val imageUrl: String,
    val category: String,
    val isFavorite: Boolean = true
)

object FavoriteAnimalData {
    private val rawSamples = listOf(
        FavoriteAnimal(
            1, "Bengal Tiger", "The majestic ruler of the Indian jungle.",
            WildlifeAssets.getImageUrl("Tiger") ?: "",
            "Mammals"
        ),
        FavoriteAnimal(
            2, "Asian Elephant", "Gentle giants of the Karnataka forests.",
            WildlifeAssets.getImageUrl("Elephant") ?: "",
            "Mammals"
        ),
        FavoriteAnimal(
            3, "Indian Leopard", "Elusive and perfectly camouflaged hunter.",
            WildlifeAssets.getImageUrl("Leopard") ?: "",
            "Mammals"
        ),
        FavoriteAnimal(
            4, "Black Panther", "The mysterious 'Ghost of the Forest' in Kabini.",
            WildlifeAssets.getImageUrl("Panther") ?: "",
            "Endangered"
        ),
        FavoriteAnimal(
            5, "Spotted Deer", "Graceful creatures seen across the forest.",
            WildlifeAssets.getImageUrl("Deer") ?: "",
            "Karnataka Wildlife"
        )
    )

    /**
     * Filtered list of favorite animals. 
     * Hides any card that lacks a verified high-quality wildlife image.
     */
    val samples = rawSamples.filter { it.imageUrl.isNotEmpty() }
}
