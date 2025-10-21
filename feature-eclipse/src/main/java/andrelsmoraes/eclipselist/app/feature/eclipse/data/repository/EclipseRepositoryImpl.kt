package andrelsmoraes.eclipselist.app.feature.eclipse.data.repository

import andrelsmoraes.eclipselist.app.feature.eclipse.data.api.EclipseApi
import andrelsmoraes.eclipselist.app.feature.eclipse.data.response.EclipseDto
import andrelsmoraes.eclipselist.app.feature.eclipse.domain.mapper.toModel
import andrelsmoraes.eclipselist.app.feature.eclipse.domain.model.Eclipse
import andrelsmoraes.eclipselist.app.feature.eclipse.domain.repository.EclipseRepository
import andrelsmoraes.eclipselist.app.network.data.mapper.getData
import javax.inject.Inject

/**
 * Implementation of [EclipseRepository] that uses an in-memory data store and fetches data from
 * the [EclipseApi].
 *
 * TODO Replace in-memory storage with a persistent local database
 * TODO Implement offline-first strategy and data synchronization using a worker
 *
 * @param eclipseApi The API service for fetching eclipse data.
 */
class EclipseRepositoryImpl @Inject constructor(
    val eclipseApi: EclipseApi,
) : EclipseRepository {
    private val inMemoryData: MutableSet<Eclipse> = mutableSetOf()

    override suspend fun create(eclipse: Eclipse) {
        inMemoryData.add(eclipse)
    }

    override suspend fun listAll(): List<Eclipse> {
        if (inMemoryData.isEmpty()) {
            importFromApi()
        }
        return inMemoryData.toList()
    }

    private suspend fun importFromApi() =
        eclipseApi.listAll()
            .getData()
            ?.map(EclipseDto::toModel)
            ?.forEach { create(it) }
}
