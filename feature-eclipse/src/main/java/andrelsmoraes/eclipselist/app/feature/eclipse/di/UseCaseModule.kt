package andrelsmoraes.eclipselist.app.feature.eclipse.di

import andrelsmoraes.eclipselist.app.feature.eclipse.domain.usecase.ListAllEclipsesUseCase
import andrelsmoraes.eclipselist.app.feature.eclipse.domain.usecase.ListAllEclipsesUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
abstract class UseCaseModule {

    @Binds
    abstract fun bindListAllEclipsesUseCase(
        useCase: ListAllEclipsesUseCaseImpl
    ): ListAllEclipsesUseCase
}
