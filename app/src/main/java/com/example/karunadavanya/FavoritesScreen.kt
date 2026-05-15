package com.example.karunadavanya

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

@Composable
fun FavoritesScreen() {
    var searchQuery by remember { mutableStateOf("") }
    
    // In a real app, this would be managed by a ViewModel/State
    val favoriteAnimals = remember { FavoriteAnimalData.samples.toMutableStateList() }

    val filteredFavorites = remember(searchQuery, favoriteAnimals) {
        favoriteAnimals.filter { 
            it.name.contains(searchQuery, ignoreCase = true) || 
            it.description.contains(searchQuery, ignoreCase = true)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Search Bar
        WildlifeSearchBar(
            query = searchQuery,
            onQueryChange = { searchQuery = it },
            modifier = Modifier.padding(16.dp)
        )

        if (filteredFavorites.isEmpty()) {
            EmptyFavoritesState()
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(1), // Using 1 column for the large luxury cards
                contentPadding = PaddingValues(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                item {
                    Text(
                        text = stringResource(R.string.title_favorites),
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp)
                    )
                }
                
                items(filteredFavorites, key = { it.id }) { animal ->
                    FavoriteAnimalCard(
                        animal = animal,
                        onRemoveFavorite = { 
                            favoriteAnimals.removeIf { it.id == animal.id }
                        }
                    )
                }
            }
        }
    }
}
