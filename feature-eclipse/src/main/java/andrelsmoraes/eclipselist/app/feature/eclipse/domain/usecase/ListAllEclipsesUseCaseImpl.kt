package andrelsmoraes.eclipselist.app.feature.eclipse.domain.usecase

import andrelsmoraes.eclipselist.app.feature.eclipse.domain.model.Eclipse
import andrelsmoraes.eclipselist.app.feature.eclipse.domain.repository.EclipseRepository
import javax.inject.Inject

class ListAllEclipsesUseCaseImpl @Inject constructor(
    val eclipseRepository: EclipseRepository
) : ListAllEclipsesUseCase {

    override suspend operator fun invoke(): List<Eclipse> =
        eclipseRepository.listAll()
            .sortedBy(Eclipse::date)
}
