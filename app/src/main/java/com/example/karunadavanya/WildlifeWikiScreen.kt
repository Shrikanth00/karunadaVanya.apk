package com.example.karunadavanya

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun WildlifeWikiScreen() {
    var searchQuery by remember { mutableStateOf("") }
    val categories = listOf(
        stringResource(R.string.category_all),
        stringResource(R.string.category_mammals),
        stringResource(R.string.category_birds),
        stringResource(R.string.category_reptiles),
        stringResource(R.string.category_endangered)
    )
    var selectedCategory by remember { mutableStateOf(categories[0]) }

    val filteredAnimals = remember(searchQuery, selectedCategory, categories) {
        WildlifeData.animals.filter { animal ->
            val isAll = selectedCategory == categories[0]
            val categoryMatches = when (selectedCategory) {
                categories[1] -> animal.category == "Mammals"
                categories[2] -> animal.category == "Birds"
                categories[3] -> animal.category == "Reptiles"
                categories[4] -> animal.category == "Endangered"
                else -> true
            }
            
            (isAll || categoryMatches) &&
                    (animal.name.contains(searchQuery, ignoreCase = true) || 
                     animal.description.contains(searchQuery, ignoreCase = true))
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Header Section
        Column(modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp)) {
            Text(
                text = stringResource(R.string.title_wildlife_wiki),
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = (-0.5).sp
                ),
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = stringResource(R.string.hint_search_wiki),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Search Bar Section
        WildlifeSearchBar(
            query = searchQuery,
            onQueryChange = { searchQuery = it },
            modifier = Modifier.padding(horizontal = 24.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Category Selection
        WildlifeCategoryChips(
            categories = categories,
            selectedCategory = selectedCategory,
            onCategorySelected = { selectedCategory = it }
        )

        // Results Grid
        if (filteredAnimals.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "No wildlife found in this forest...",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(1),
                contentPadding = PaddingValues(top = 8.dp, bottom = 24.dp),
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filteredAnimals, key = { it.id }) { animal ->
                    WildlifeCard(
                        wildlife = animal,
                        onClick = { /* TODO: Open Details */ }
                    )
                }
            }
        }
    }
}
