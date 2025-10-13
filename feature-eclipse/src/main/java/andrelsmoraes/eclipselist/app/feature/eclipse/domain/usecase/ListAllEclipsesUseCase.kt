package andrelsmoraes.eclipselist.app.feature.eclipse.domain.usecase

import andrelsmoraes.eclipselist.app.feature.eclipse.domain.model.Eclipse

/**
 * Use case for listing all eclipses.
 */
interface ListAllEclipsesUseCase {

    /**
     * Invokes the use case to retrieve a list of all eclipses.
     *
     * @return A list of [Eclipse] objects.
     */
    suspend operator fun invoke(): List<Eclipse>
}
