package andrelsmoraes.eclipselist.app.feature.eclipse.data.repository

import andrelsmoraes.eclipselist.app.feature.eclipse.data.api.EclipseApi
import andrelsmoraes.eclipselist.app.feature.eclipse.data.response.EclipseDto
import andrelsmoraes.eclipselist.app.feature.eclipse.domain.mapper.toModel
import andrelsmoraes.eclipselist.app.feature.eclipse.domain.model.Eclipse
import andrelsmoraes.eclipselist.app.feature.eclipse.domain.repository.EclipseRepository
import andrelsmoraes.eclipselist.app.network.data.mapper.getData
import javax.inject.Inject

class EclipseRepositoryImpl @Inject constructor(
    //TODO use local database - DAO
    val eclipseApi: EclipseApi
) : EclipseRepository {
    private val inMemoryData: MutableSet<Eclipse> = mutableSetOf()

    override suspend fun create(eclipse: Eclipse) {
        inMemoryData.add(eclipse)
        // TODO send to API
    }

    override suspend fun listAll(): List<Eclipse> {
        if (inMemoryData.isEmpty()) {
            importFromApi()
        }
        return inMemoryData.toList()
    }

    //TODO offline first strategy - move sync to a worker
    private suspend fun importFromApi() =
        eclipseApi.listAll()
            .getData()
            ?.map(EclipseDto::toModel)
            ?.forEach { create(it) }
}
