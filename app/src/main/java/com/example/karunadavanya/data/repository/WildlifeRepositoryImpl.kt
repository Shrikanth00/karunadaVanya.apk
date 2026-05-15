package com.example.karunadavanya.data.repository

import com.example.karunadavanya.Wildlife
import com.example.karunadavanya.WildlifeData
import com.example.karunadavanya.util.Resource
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

/**
 * Concrete implementation of WildlifeRepository.
 * Currently uses local dummy data, ready to be swapped with Firestore or Room.
 */
class WildlifeRepositoryImpl : WildlifeRepository {

    override fun getWildlife(): Flow<Resource<List<Wildlife>>> = flow {
        emit(Resource.Loading)
        try {
            // Simulate network/db delay
            delay(1000)
            emit(Resource.Success(WildlifeData.animals))
        } catch (e: Exception) {
            emit(Resource.Error("Failed to fetch wildlife", e))
        }
    }

    override fun getWildlifeByCategory(category: String): Flow<Resource<List<Wildlife>>> = flow {
        emit(Resource.Loading)
        try {
            delay(800)
            val filtered = if (category == "All") {
                WildlifeData.animals
            } else {
                WildlifeData.animals.filter { it.category == category }
            }
            emit(Resource.Success(filtered))
        } catch (e: Exception) {
            emit(Resource.Error("Failed to filter wildlife", e))
        }
    }

    override suspend fun toggleFavorite(animalId: Int) {
        // Future logic for updating Firestore or Room
    }
}
