package andrelsmoraes.eclipselist.app.feature.eclipse.di

import andrelsmoraes.eclipselist.app.feature.eclipse.data.api.EclipseApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit

@Module
@InstallIn(SingletonComponent::class)
object ApiModule {

    @Provides
    fun provideEclipseApi(retrofit: Retrofit): EclipseApi =
        retrofit.create(EclipseApi::class.java)
}
