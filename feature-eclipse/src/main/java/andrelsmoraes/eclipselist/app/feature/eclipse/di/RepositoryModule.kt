package andrelsmoraes.eclipselist.app.feature.eclipse.di

import andrelsmoraes.eclipselist.app.feature.eclipse.data.repository.EclipseRepositoryImpl
import andrelsmoraes.eclipselist.app.feature.eclipse.domain.repository.EclipseRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindEclipseRepository(repository: EclipseRepositoryImpl): EclipseRepository
}
