package andrelsmoraes.eclipselist.core.database.di

import andrelsmoraes.eclipselist.core.database.EclipseListDatabase
import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent

private const val DATABASE_NAME = "eclipse_list_db"

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    fun providesDatabase(
        @ApplicationContext context: Context
    ): RoomDatabase.Builder<EclipseListDatabase> =
        Room.databaseBuilder(
            context = context,
            klass = EclipseListDatabase::class.java,
            name = DATABASE_NAME
        )
}
