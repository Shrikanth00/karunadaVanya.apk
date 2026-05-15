package com.example.karunadavanya.data.repository

import com.example.karunadavanya.Wildlife
import com.example.karunadavanya.util.Resource
import kotlinx.coroutines.flow.Flow

/**
 * Interface defining the contract for Wildlife data operations.
 * Future-proofed for Firestore/Room integration.
 */
interface WildlifeRepository {
    fun getWildlife(): Flow<Resource<List<Wildlife>>>
    fun getWildlifeByCategory(category: String): Flow<Resource<List<Wildlife>>>
    suspend fun toggleFavorite(animalId: Int)
}
