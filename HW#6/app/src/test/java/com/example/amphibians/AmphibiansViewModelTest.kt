package com.example.amphibians

import com.example.amphibians.fake.FakeDataSource
import com.example.amphibians.fake.FakeNetworkAmphibiansRepository
import com.example.amphibians.rules.TestDispatcherRule
import com.example.amphibians.ui.screens.AmphibiansUiState
import com.example.amphibians.ui.screens.AmphibiansViewModel
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class AmphibiansViewModelTest {

    @get:Rule
    val testDispatcher = TestDispatcherRule()

    @Test
    fun amphibiansViewModel_getAmphibians_verifySuccess() = runTest {
        val viewModel = AmphibiansViewModel(
            amphibiansRepository = FakeNetworkAmphibiansRepository()
        )
        assertEquals(
            AmphibiansUiState.Success(FakeDataSource.amphibianList),
            viewModel.amphibiansUiState
        )
    }

    @Test
    fun amphibiansViewModel_getAmphibians_verifyError() = runTest {
        val viewModel = AmphibiansViewModel(
            amphibiansRepository = FakeNetworkAmphibiansRepository(shouldThrowError = true)
        )
        assertTrue(viewModel.amphibiansUiState is AmphibiansUiState.Error)
    }
}
