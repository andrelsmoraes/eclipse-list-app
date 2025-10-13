package andrelsmoraes.eclipselist.app.feature.eclipse.domain.repository

import andrelsmoraes.eclipselist.app.feature.eclipse.domain.model.Eclipse

/**
 * Repository interface for managing eclipse data.
 */
interface EclipseRepository {

    /**
     * Creates a new eclipse entry in the repository.
     *
     * @param eclipse The [Eclipse] object to be created.
     */
    suspend fun create(eclipse: Eclipse)

    /**
     * Lists all eclipses stored in the repository.
     *
     * @return A list of [Eclipse] objects.
     */
    suspend fun listAll(): List<Eclipse>
}
