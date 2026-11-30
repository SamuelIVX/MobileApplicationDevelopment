package com.example.amphibians.data

import com.example.amphibians.model.Amphibian
import com.example.amphibians.network.AmphibiansApiService

/**
 * Repository interface defining operations for accessing amphibian data.
 */
interface AmphibiansRepository {
    /**
     * Fetches the list of amphibians from the underlying data source.
     */
    suspend fun getAmphibians(): List<Amphibian>
}

/**
 * Network implementation of [AmphibiansRepository] backed by Retrofit.
 */
class DefaultAmphibiansRepository(
    private val amphibiansApiService: AmphibiansApiService
) : AmphibiansRepository {
    override suspend fun getAmphibians(): List<Amphibian> = amphibiansApiService.getAmphibians()
}
