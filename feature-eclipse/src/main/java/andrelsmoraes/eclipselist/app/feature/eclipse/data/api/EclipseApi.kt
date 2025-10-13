package andrelsmoraes.eclipselist.app.feature.eclipse.data.api

import andrelsmoraes.eclipselist.app.feature.eclipse.data.response.EclipseDto
import retrofit2.Response
import retrofit2.http.GET

/**
 * Retrofit API interface for fetching eclipse data.
 */
interface EclipseApi {

    /**
     * Fetches a list of all eclipses from the API.
     *
     * TODO Implement pagination when the API supports it
     *
     * @return A [Response] containing a list of [EclipseDto] objects.
     */
    @GET("eclipses")
    suspend fun listAll(): Response<List<EclipseDto>>
}
