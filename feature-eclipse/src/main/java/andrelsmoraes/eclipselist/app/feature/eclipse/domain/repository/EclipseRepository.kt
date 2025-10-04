package andrelsmoraes.eclipselist.app.feature.eclipse.domain.repository

import andrelsmoraes.eclipselist.app.feature.eclipse.domain.model.Eclipse

interface EclipseRepository {

    suspend fun create(eclipse: Eclipse)

    suspend fun listAll(): List<Eclipse>
}
