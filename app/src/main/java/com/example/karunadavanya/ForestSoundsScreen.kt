package com.example.karunadavanya

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.karunadavanya.ui.viewmodel.ForestSoundsViewModel

@Composable
fun ForestSoundsScreen(
    viewModel: ForestSoundsViewModel = viewModel()
) {
    var searchQuery by remember { mutableStateOf("") }
    val currentSound by viewModel.currentSound.collectAsState()
    val isPlaying by viewModel.isPlaying.collectAsState()
    val progress by viewModel.playbackProgress.collectAsState()

    val filteredSounds = remember(searchQuery) {
        ForestSoundData.sounds.filter {
            it.title.contains(searchQuery, ignoreCase = true) ||
            it.description.contains(searchQuery, ignoreCase = true)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Search Bar Section
            WildlifeSearchBar(
                query = searchQuery,
                onQueryChange = { searchQuery = it },
                modifier = Modifier.padding(16.dp)
            )

            if (filteredSounds.isEmpty()) {
                EmptySoundsState()
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = if (currentSound != null) 110.dp else 16.dp)
                ) {
                    item {
                        Text(
                            text = stringResource(R.string.sounds_nature_melodies),
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }

                    items(filteredSounds, key = { it.id }) { sound ->
                        SoundCard(
                            sound = sound,
                            isCurrentlyPlaying = currentSound?.id == sound.id && isPlaying,
                            onPlayClick = { viewModel.togglePlayPause(sound) }
                        )
                    }
                }
            }
        }

        // Animated Mini Player
        AnimatedVisibility(
            visible = currentSound != null,
            enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { it }) + fadeOut(),
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            currentSound?.let { sound ->
                MiniSoundPlayer(
                    sound = sound,
                    isPlaying = isPlaying,
                    progress = progress,
                    onTogglePlay = { viewModel.togglePlayPause(sound) }
                )
            }
        }
    }
}
