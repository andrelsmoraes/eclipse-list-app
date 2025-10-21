package andrelsmoraes.eclipselist.core.database

import andrelsmoraes.eclipselist.core.database.data.entity.EclipseEntity
import andrelsmoraes.eclipselist.core.database.data.entity.EclipseRegionCrossRef
import andrelsmoraes.eclipselist.core.database.data.entity.RegionEntity
import andrelsmoraes.eclipselist.core.database.util.DateTypeConverter
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(
    entities = [
        EclipseEntity::class,
        RegionEntity::class,
        EclipseRegionCrossRef::class
    ],
    version = 1
)
@TypeConverters(
    value = [
        DateTypeConverter::class
    ]
)
abstract class EclipseListDatabase : RoomDatabase() {
}