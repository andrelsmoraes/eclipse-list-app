package andrelsmoraes.eclipselist.app.feature.eclipse.domain.usecase

import andrelsmoraes.eclipselist.app.feature.eclipse.domain.model.Eclipse

interface ListAllEclipsesUseCase {

    suspend operator fun invoke(): List<Eclipse>
}
