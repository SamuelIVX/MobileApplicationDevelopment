package com.example.amphibians

import com.example.amphibians.data.DefaultAmphibiansRepository
import com.example.amphibians.fake.FakeAmphibiansApiService
import com.example.amphibians.fake.FakeDataSource
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class DefaultAmphibiansRepositoryTest {

    @Test
    fun defaultAmphibiansRepository_getAmphibians_verifyDataMatch() = runTest {
        val repository = DefaultAmphibiansRepository(
            amphibiansApiService = FakeAmphibiansApiService()
        )
        assertEquals(FakeDataSource.amphibianList, repository.getAmphibians())
    }
}
