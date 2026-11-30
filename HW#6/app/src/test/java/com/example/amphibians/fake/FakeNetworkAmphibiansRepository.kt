package com.example.amphibians.fake

import com.example.amphibians.data.AmphibiansRepository
import com.example.amphibians.model.Amphibian
import java.io.IOException

class FakeNetworkAmphibiansRepository(
    private val shouldThrowError: Boolean = false
) : AmphibiansRepository {
    override suspend fun getAmphibians(): List<Amphibian> {
        if (shouldThrowError) {
            throw IOException("Simulated network failure")
        }
        return FakeDataSource.amphibianList
    }
}
