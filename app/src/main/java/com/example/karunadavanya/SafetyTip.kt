package com.example.karunadavanya

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Warning
import androidx.compose.ui.graphics.vector.ImageVector

enum class DangerLevel {
    LOW, MEDIUM, HIGH, EXTREME
}

data class SafetyTip(
    val id: Int,
    val title: String,
    val description: String,
    val steps: List<String>,
    val dangerLevel: DangerLevel,
    val icon: ImageVector
)

object SafetyData {
    val sampleTips = listOf(
        SafetyTip(
            1,
            "Elephant Encounter",
            "What to do if you come across a wild elephant on the road or in the forest.",
            listOf(
                "Maintain a distance of at least 50 meters.",
                "Do not use camera flash or honk your horn.",
                "If the elephant charges, move in a zigzag pattern.",
                "Avoid standing between a mother and her calf."
            ),
            DangerLevel.EXTREME,
            Icons.Default.Warning
        ),
        SafetyTip(
            2,
            "Leopard Safety",
            "Leopards are elusive but can be dangerous if cornered or if they have cubs.",
            listOf(
                "Do not run; it triggers their hunting instinct.",
                "Back away slowly while keeping eye contact.",
                "Make yourself appear larger by raising your arms.",
                "Make loud noises to discourage the animal."
            ),
            DangerLevel.HIGH,
            Icons.Default.Warning
        ),
        SafetyTip(
            3,
            "Snakebite Precautions",
            "Immediate steps to take if someone is bitten by a snake.",
            listOf(
                "Keep the victim calm and restrict movement.",
                "Keep the bitten limb below the level of the heart.",
                "Do not try to suck out the venom or apply a tourniquet.",
                "Note the appearance of the snake and rush to the nearest hospital."
            ),
            DangerLevel.HIGH,
            Icons.Default.Warning
        ),
        SafetyTip(
            4,
            "Forest Travel",
            "General safety guidelines for traveling through wildlife corridors.",
            listOf(
                "Always stay inside your vehicle.",
                "Avoid traveling after sunset when animals are most active.",
                "Do not feed any wild animals.",
                "Dispose of food waste properly to avoid attracting animals."
            ),
            DangerLevel.MEDIUM,
            Icons.Default.Info
        )
    )
}
