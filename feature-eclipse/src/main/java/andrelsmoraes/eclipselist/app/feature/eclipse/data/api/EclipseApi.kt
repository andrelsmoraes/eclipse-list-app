package andrelsmoraes.eclipselist.app.feature.eclipse.data.api

import andrelsmoraes.eclipselist.app.feature.eclipse.data.response.EclipseDto
import retrofit2.Response
import retrofit2.http.GET

interface EclipseApi {

    @GET("eclipses")
    suspend fun listAll(): Response<List<EclipseDto>>
}
