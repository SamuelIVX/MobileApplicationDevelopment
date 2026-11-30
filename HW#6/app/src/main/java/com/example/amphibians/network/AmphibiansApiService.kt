package com.example.amphibians.network

import com.example.amphibians.model.Amphibian
import retrofit2.http.GET

/**
 * Retrofit network service interface for the amphibians endpoint.
 */
interface AmphibiansApiService {
    /**
     * Retrieves the complete list of amphibians from the server.
     */
    @GET("amphibians")
    suspend fun getAmphibians(): List<Amphibian>
}
