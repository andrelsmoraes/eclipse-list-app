package andrelsmoraes.eclipselist.app.feature.eclipse.ui.list

import andrelsmoraes.eclipselist.app.feature.eclipse.domain.model.Eclipse
import andrelsmoraes.eclipselist.app.feature.eclipse.domain.model.Type
import andrelsmoraes.eclipselist.app.feature.eclipse.domain.usecase.ListAllEclipsesUseCase
import app.cash.turbine.test
import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.confirmVerified
import io.mockk.mockk
import kotlinx.coroutines.delay
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Test
import java.time.LocalDate
import java.util.UUID

class EclipseListViewModelTest {

    private val listAllEclipsesUseCase: ListAllEclipsesUseCase = mockk()
    private val eclipseUiMapper: EclipseUiMapper = mockk()
    private lateinit var viewModel: EclipseListViewModel

    @After
    fun tearDown() {
        confirmVerified(
            listAllEclipsesUseCase, eclipseUiMapper
        )
    }

    @Test
    fun emitsLoadingAndSuccessState_whenEclipsesAreLoadedSuccessfully() = runTest {
        val eclipses = listOf(
            Eclipse(
                UUID.fromString("88a2634d-da85-4b91-9add-b6b7331b283d"),
                LocalDate.of(2026, 5, 20),
                Type.SOLAR_TOTAL,
                listOf(UUID.fromString("9eb65e23-8e76-4524-85f5-d570ea3cf3ea"))
            ),
            Eclipse(
                UUID.fromString("77b2634d-da85-4b91-9add-b6b7331b283d"),
                LocalDate.of(2025, 4, 8),
                Type.LUNAR_PARTIAL,
                listOf(UUID.fromString("4d777c2e-5e99-49b3-a805-43f8b326f1ae"))
            )
        )
        val uiItems = listOf(
            EclipseUiItem(
                id = UUID.fromString("88a2634d-da85-4b91-9add-b6b7331b283d"),
                date = "May 20, 2026",
                typeText = "Solar (Total)",
                typeIcon = {}
            ),
            EclipseUiItem(
                id = UUID.fromString("77b2634d-da85-4b91-9add-b6b7331b283d"),
                date = "April 8, 2025",
                typeText = "Lunar (Partial)",
                typeIcon = {}
            )
        )
        coEvery { listAllEclipsesUseCase() } coAnswers {
            delay(250)
            eclipses
        }
        coEvery { eclipseUiMapper.toUiItem(any()) } returnsMany uiItems

        viewModel = EclipseListViewModel(listAllEclipsesUseCase, eclipseUiMapper)

        viewModel.uiState.test {
            awaitItem() shouldBe EclipseListUiState.Loading
            awaitItem() shouldBe EclipseListUiState.Content(eclipses = uiItems)
        }

        coVerify(exactly = 1) {
            listAllEclipsesUseCase()
            eclipseUiMapper.toUiItem(eclipses[0])
            eclipseUiMapper.toUiItem(eclipses[1])
        }
    }

    @Test
    fun emitsLoadingAndEmptyState_whenNoEclipsesAreAvailable() = runTest {
        coEvery { listAllEclipsesUseCase() } coAnswers {
            delay(250)
            emptyList()
        }

        viewModel = EclipseListViewModel(listAllEclipsesUseCase, eclipseUiMapper)

        viewModel.uiState.test {
            awaitItem() shouldBe EclipseListUiState.Loading
            awaitItem() shouldBe EclipseListUiState.Empty()
        }

        coVerify(exactly = 1) { listAllEclipsesUseCase() }
        coVerify(exactly = 0) { eclipseUiMapper.toUiItem(any()) }
    }

    @Test
    fun emitsLoadingAndGenericErrorState_whenUseCaseThrowsException() = runTest {
        coEvery { listAllEclipsesUseCase() } coAnswers {
            delay(250)
            throw Exception("Unexpected error")
        }

        viewModel = EclipseListViewModel(listAllEclipsesUseCase, eclipseUiMapper)

        viewModel.uiState.test {
            awaitItem() shouldBe EclipseListUiState.Loading
            awaitItem() shouldBe EclipseListUiState.Empty(errorState = ErrorState.Generic)
        }

        coVerify(exactly = 1) { listAllEclipsesUseCase() }
    }

    @Test
    fun updatesUiStateToDismissError_whenErrorIsDismissed() = runTest {
        coEvery { listAllEclipsesUseCase() } coAnswers {
            delay(250)
            throw Exception("Unexpected error")
        }

        viewModel = EclipseListViewModel(listAllEclipsesUseCase, eclipseUiMapper)

        viewModel.uiState.test {
            awaitItem() shouldBe EclipseListUiState.Loading
            awaitItem() shouldBe EclipseListUiState.Empty(errorState = ErrorState.Generic)
        }

        viewModel.onDismissError()

        viewModel.uiState.test {
            awaitItem() shouldBe EclipseListUiState.Empty(errorState = ErrorState.None)
        }

        coVerify(exactly = 1) { listAllEclipsesUseCase() }
    }
}
