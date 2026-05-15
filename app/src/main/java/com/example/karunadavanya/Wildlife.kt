package com.example.karunadavanya

import com.example.karunadavanya.util.WildlifeAssets

data class Wildlife(
    val id: Int,
    val name: String,
    val category: String,
    val description: String,
    val imageUrl: String,
    val isFavorite: Boolean = false
)

object WildlifeData {
    private val allAnimals = listOf(
        Wildlife(
            1, "Bengal Tiger", "Mammals",
            "The majestic ruler of the Indian jungle, known for its incredible strength and iconic orange-black stripes.",
            WildlifeAssets.getImageUrl("Tiger") ?: ""
        ),
        Wildlife(
            2, "Indian Leopard", "Mammals",
            "An elusive and powerful climber, perfectly camouflaged and known for its stealth in the Western Ghats.",
            WildlifeAssets.getImageUrl("Leopard") ?: ""
        ),
        Wildlife(
            3, "Asian Elephant", "Mammals",
            "Highly intelligent and social gentle giants found in the lush forests of Bandipur and Nagarhole.",
            WildlifeAssets.getImageUrl("Elephant") ?: ""
        ),
        Wildlife(
            4, "Black Panther", "Endangered",
            "A rare melanistic leopard, often called the 'Ghost of the Forest' in the Kabini region.",
            WildlifeAssets.getImageUrl("Panther") ?: ""
        ),
        Wildlife(
            5, "King Cobra", "Reptiles",
            "The world's longest venomous snake, a legendary predator found in the Agumbe rainforests.",
            WildlifeAssets.getImageUrl("Snake") ?: ""
        ),
        Wildlife(
            6, "Great Hornbill", "Birds",
            "Recognizable by its massive beak and rhythmic wingbeats, a true icon of the evergreen forests.",
            WildlifeAssets.getImageUrl("Bird") ?: ""
        ),
        Wildlife(
            7, "Sloth Bear", "Mammals",
            "Shaggy-coated and reclusive, these bears are famous for their unique diet and nocturnal habits.",
            WildlifeAssets.getImageUrl("Bear") ?: ""
        )
    )

    /**
     * Production-ready filtered list. 
     * Hides any animal card that lacks a verified high-quality wildlife image.
     */
    val animals = allAnimals.filter { it.imageUrl.isNotEmpty() }

    val categories = listOf("All", "Mammals", "Birds", "Reptiles", "Endangered", "Karnataka Wildlife")
}
