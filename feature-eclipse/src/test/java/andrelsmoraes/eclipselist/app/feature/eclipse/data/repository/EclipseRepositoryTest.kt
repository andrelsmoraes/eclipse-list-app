package andrelsmoraes.eclipselist.app.feature.eclipse.data.repository

import andrelsmoraes.eclipselist.app.feature.eclipse.data.api.EclipseApi
import andrelsmoraes.eclipselist.app.feature.eclipse.data.response.EclipseDto
import andrelsmoraes.eclipselist.app.feature.eclipse.domain.model.Eclipse
import andrelsmoraes.eclipselist.app.feature.eclipse.domain.model.Type
import andrelsmoraes.eclipselist.app.feature.eclipse.domain.repository.EclipseRepository
import io.kotest.matchers.collections.shouldBeEmpty
import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.confirmVerified
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.After
import org.junit.Before
import org.junit.Test
import retrofit2.Response
import java.time.LocalDate
import java.util.UUID


class EclipseRepositoryTest {

    private val eclipseApi: EclipseApi = mockk()
    private lateinit var repository: EclipseRepository

    @Before
    fun setUp() {
        repository = EclipseRepositoryImpl(eclipseApi)
    }

    @After
    fun tearDown() {
        confirmVerified(
            eclipseApi,
        )
    }

    @Test
    fun create_addsEclipseToInMemoryData() = runTest {
        val id = UUID.randomUUID()
        val date = LocalDate.of(2025, 4, 8)

        val eclipse = Eclipse(
            id,
            date,
            Type.SOLAR_TOTAL,
            listOf(UUID.fromString("9eb65e23-8e76-4524-85f5-d570ea3cf3ea"))
        )

        repository.create(eclipse)

        val result = repository.listAll()

        result.shouldHaveSize(1)
        with(result.first()) {
            id shouldBe id
            date shouldBe date
            type shouldBe Type.SOLAR_TOTAL
            regionIds shouldBe listOf(UUID.fromString("9eb65e23-8e76-4524-85f5-d570ea3cf3ea"))
        }

        coVerify(exactly = 0) { eclipseApi.listAll() }
    }

    @Test
    fun listAll_returnsEclipsesFromApi_whenInMemoryDataIsEmpty() = runTest {
        val date = LocalDate.of(2025, 4, 8)

        val dto = EclipseDto(
            "88a2634d-da85-4b91-9add-b6b7331b283d",
            date,
            "SOLAR_TOTAL",
            listOf("9eb65e23-8e76-4524-85f5-d570ea3cf3ea")
        )
        coEvery { eclipseApi.listAll() } returns Response.success(listOf(dto))

        val result = repository.listAll()

        result shouldHaveSize 1
        with(result.first()) {
            id shouldBe UUID.fromString("88a2634d-da85-4b91-9add-b6b7331b283d")
            date shouldBe date
            type shouldBe Type.SOLAR_TOTAL
            regionIds shouldBe listOf(UUID.fromString("9eb65e23-8e76-4524-85f5-d570ea3cf3ea"))
        }

        coVerify(exactly = 1) { eclipseApi.listAll() }
    }

    @Test
    fun listAll_returnsInMemoryData_whenNotEmpty() = runTest {
        val id = UUID.fromString("88a2634d-da85-4b91-9add-b6b7331b283d")
        val date = LocalDate.of(2025, 4, 8)

        val eclipse = Eclipse(
            id,
            date,
            Type.SOLAR_TOTAL,
            listOf(UUID.fromString("9eb65e23-8e76-4524-85f5-d570ea3cf3ea"))
        )

        repository.create(eclipse)

        val result = repository.listAll()

        result shouldHaveSize 1
        with(result.first()) {
            id shouldBe UUID.fromString("88a2634d-da85-4b91-9add-b6b7331b283d")
            date shouldBe date
            type shouldBe Type.SOLAR_TOTAL
            regionIds shouldBe listOf(UUID.fromString("9eb65e23-8e76-4524-85f5-d570ea3cf3ea"))
        }

        coVerify(exactly = 0) { eclipseApi.listAll() }
    }

    @Test
    fun listAll_handlesApiErrorGracefully() = runTest {
        val errorBody = "".toResponseBody("application/json".toMediaTypeOrNull())
        coEvery { eclipseApi.listAll() } returns Response.error(500, errorBody)

        val result = repository.listAll()

        result.shouldBeEmpty()

        coVerify(exactly = 1) { eclipseApi.listAll() }
    }
}
