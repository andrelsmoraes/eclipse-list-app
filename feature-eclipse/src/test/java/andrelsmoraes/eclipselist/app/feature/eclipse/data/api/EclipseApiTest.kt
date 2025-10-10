package andrelsmoraes.eclipselist.app.feature.eclipse.data.api

import andrelsmoraes.eclipselist.app.network.di.NetworkModule
import com.squareup.moshi.JsonDataException
import io.kotest.assertions.throwables.shouldThrow
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldBe
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Before
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import java.time.LocalDate

@ExperimentalCoroutinesApi
class EclipseApiTest {

    private lateinit var eclipseApi: EclipseApi
    private lateinit var mockWebServer: MockWebServer

    private val moshi = NetworkModule.provideMoshi()

    private val validJson: String = """
        [
            {
              "id": "88a2634d-da85-4b91-9add-b6b7331b283d",
              "date": "2025-04-08",
              "type": "SOLAR_TOTAL",
              "regionIds": [
                "9eb65e23-8e76-4524-85f5-d570ea3cf3ea"
              ]
            },
            {
              "id": "88a2634d-da85-4b91-9add-b6b7331b283d",
              "date": "2026-05-20",
              "type": "LUNAR_PARTIAL",
              "regionIds": [
                "9eb65e23-8e76-4524-85f5-d570ea3cf3ea",
                "4d777c2e-5e99-49b3-a805-43f8b326f1ae"
              ]
            }
        ]
        """.trimIndent()

    @Before
    fun setUp() {
        mockWebServer = MockWebServer()
        val retrofit = Retrofit.Builder()
            .baseUrl(mockWebServer.url("/"))
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
        eclipseApi = retrofit.create(EclipseApi::class.java)
    }

    @After
    fun tearDown() {
        mockWebServer.shutdown()
    }

    @Test
    fun listAll_returnsEclipseList_whenResponseIsSuccessful() = runTest {
        val mockResponse = MockResponse()
            .setResponseCode(200)
            .setBody(validJson)
        mockWebServer.enqueue(mockResponse)

        val response = eclipseApi.listAll()

        response.isSuccessful shouldBe true
        with(response.body()) {
            shouldNotBeNull()
            size shouldBe 2

            // item 1
            with(get(0)) {
                type shouldBe "SOLAR_TOTAL"
                date shouldBe LocalDate.of(2025, 4, 8)
                regionIds shouldBe listOf("9eb65e23-8e76-4524-85f5-d570ea3cf3ea")
            }

            // item 2
            with(get(1)) {
                type shouldBe "LUNAR_PARTIAL"
                date shouldBe LocalDate.of(2026, 5, 20)
                regionIds shouldBe listOf(
                    "9eb65e23-8e76-4524-85f5-d570ea3cf3ea",
                    "4d777c2e-5e99-49b3-a805-43f8b326f1ae"
                )
            }
        }
    }

    @Test
    fun listAll_returnsEmptyList_whenResponseIsEmpty() = runTest {
        val mockResponse = MockResponse()
            .setResponseCode(200)
            .setBody("[]")
        mockWebServer.enqueue(mockResponse)

        val response = eclipseApi.listAll()

        response.isSuccessful shouldBe true
        with(response.body()) {
            shouldNotBeNull()
            isEmpty() shouldBe true
        }
    }

    @Test
    fun listAll_returnsError_whenResponseIsServerError() = runTest {
        val mockResponse = MockResponse()
            .setResponseCode(500)
        mockWebServer.enqueue(mockResponse)

        val response = eclipseApi.listAll()

        response.isSuccessful shouldBe false
        response.code() shouldBe 500
    }

    @Test
    fun listAll_throwsException_whenResponseIsMalformed() = runTest {
        val mockResponse = MockResponse()
            .setResponseCode(200)
            .setBody("{malformed_json}")
        mockWebServer.enqueue(mockResponse)

        shouldThrow<JsonDataException> {
            eclipseApi.listAll()
        }
    }

    @Test
    fun listAll_throwsException_whenDateIsMalformed() = runTest {
        val invalidJsonDate: String = """
        [
            {
              "id": "88a2634d-da85-4b91-9add-b6b7331b283d",
              "date": "August 4, 2025",
              "type": "SOLAR_TOTAL",
              "regionIds": [
                "9eb65e23-8e76-4524-85f5-d570ea3cf3ea"
              ]
            }
        ]
        """.trimIndent()
        val mockResponse = MockResponse()
            .setResponseCode(200)
            .setBody(invalidJsonDate)
        mockWebServer.enqueue(mockResponse)

        shouldThrow<JsonDataException> {
            eclipseApi.listAll()
        }
    }
}
