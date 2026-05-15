package com.example.karunadavanya

import androidx.annotation.RawRes
import com.example.karunadavanya.util.WildlifeAssets

data class ForestSound(
    val id: Int,
    val title: String,
    val animalType: String,
    val description: String,
    val imageUrl: String,
    @RawRes val audioResId: Int,
    val duration: String
)

object ForestSoundData {
    private val rawSounds = listOf(
        ForestSound(
            1, "Tiger Roar", "Tiger", "The powerful and terrifying roar of a Bengal Tiger.",
            WildlifeAssets.getImageUrl("Tiger") ?: "",
            WildlifeAssets.getSoundRes("Tiger"), "0:05"
        ),
        ForestSound(
            2, "Elephant Sound", "Elephant", "The majestic trumpeting sound of an Asian Elephant in the wild.",
            WildlifeAssets.getImageUrl("Elephant") ?: "",
            WildlifeAssets.getSoundRes("Elephant"), "0:04"
        ),
        ForestSound(
            3, "Birds Chorus", "Bird", "Early morning chorus of forest birds from Bandipur.",
            WildlifeAssets.getImageUrl("Bird") ?: "",
            WildlifeAssets.getSoundRes("Bird"), "3:45"
        ),
        ForestSound(
            4, "Leopard Growl", "Leopard", "An elusive Indian Leopard growling from the canopy.",
            WildlifeAssets.getImageUrl("Leopard") ?: "",
            WildlifeAssets.getSoundRes("Leopard"), "0:03"
        ),
        ForestSound(
            5, "Black Panther", "Black Panther", "The mysterious 'Ghost of the Forest' in the Kabini region.",
            WildlifeAssets.getImageUrl("Black Panther") ?: "",
            WildlifeAssets.getSoundRes("Panther"), "0:03"
        ),
        ForestSound(
            6, "Snake Hiss", "Snake", "The warning hiss of a King Cobra spotted in the Western Ghats.",
            WildlifeAssets.getImageUrl("Snake") ?: "",
            WildlifeAssets.getSoundRes("Snake"), "0:02"
        ),
        ForestSound(
            7, "Sloth Bear", "Sloth Bear", "Shaggy-coated and reclusive, these bears are unique to the Indian subcontinent.",
            WildlifeAssets.getImageUrl("Bear") ?: "",
            WildlifeAssets.getSoundRes("Bear"), "0:04"
        )
    )

    /**
     * Filtered list of sounds. Only contains sounds with a verified wildlife image.
     * Cards with missing or invalid image mappings are automatically excluded.
     */
    val sounds = rawSounds.filter { it.imageUrl.isNotEmpty() }
}
