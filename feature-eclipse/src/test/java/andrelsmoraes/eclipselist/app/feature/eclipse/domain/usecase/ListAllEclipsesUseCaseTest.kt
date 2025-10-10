package andrelsmoraes.eclipselist.app.feature.eclipse.domain.usecase

import andrelsmoraes.eclipselist.app.feature.eclipse.domain.model.Eclipse
import andrelsmoraes.eclipselist.app.feature.eclipse.domain.model.Type
import andrelsmoraes.eclipselist.app.feature.eclipse.domain.repository.EclipseRepository
import io.kotest.assertions.throwables.shouldThrow
import io.kotest.matchers.collections.shouldBeEmpty
import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.confirmVerified
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import java.time.LocalDate
import java.util.UUID


class ListAllEclipsesUseCaseTest {

    private val eclipseRepository: EclipseRepository = mockk()
    private lateinit var listAllEclipsesUseCase: ListAllEclipsesUseCase

    @Before
    fun setUp() {
        listAllEclipsesUseCase = ListAllEclipsesUseCaseImpl(eclipseRepository)
    }

    @After
    fun tearDown() {
        confirmVerified(
            eclipseRepository,
        )
    }

    @Test
    fun returnsSortedEclipsesByDate_whenRepositoryReturnsUnsortedList() = runTest {
        val unsortedEclipses = listOf(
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
        coEvery { eclipseRepository.listAll() } returns unsortedEclipses

        val result = listAllEclipsesUseCase()

        result shouldHaveSize 2
        with(result[0]) {
            id shouldBe UUID.fromString("77b2634d-da85-4b91-9add-b6b7331b283d")
            date shouldBe LocalDate.of(2025, 4, 8)
            type shouldBe Type.LUNAR_PARTIAL
            regionIds shouldBe listOf(UUID.fromString("4d777c2e-5e99-49b3-a805-43f8b326f1ae"))
        }
        with(result[1]) {
            id shouldBe UUID.fromString("88a2634d-da85-4b91-9add-b6b7331b283d")
            date shouldBe LocalDate.of(2026, 5, 20)
            type shouldBe Type.SOLAR_TOTAL
            regionIds shouldBe listOf(UUID.fromString("9eb65e23-8e76-4524-85f5-d570ea3cf3ea"))
        }

        coVerify(exactly = 1) { eclipseRepository.listAll() }
    }

    @Test
    fun returnsEmptyList_whenRepositoryReturnsEmptyList() = runTest {
        coEvery { eclipseRepository.listAll() } returns emptyList()

        val result = listAllEclipsesUseCase()

        result.shouldBeEmpty()

        coVerify(exactly = 1) { eclipseRepository.listAll() }
    }

    @Test
    fun throwsException_whenRepositoryThrowsException() = runTest {
        coEvery { eclipseRepository.listAll() } throws RuntimeException("Repository error")

        shouldThrow<RuntimeException> {
            listAllEclipsesUseCase()
        }

        coVerify(exactly = 1) { eclipseRepository.listAll() }
    }
}
