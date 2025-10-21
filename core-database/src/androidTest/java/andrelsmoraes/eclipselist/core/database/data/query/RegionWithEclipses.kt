package andrelsmoraes.eclipselist.core.database.data.query

import andrelsmoraes.eclipselist.core.database.data.entity.EclipseEntity
import andrelsmoraes.eclipselist.core.database.data.entity.EclipseRegionCrossRef
import andrelsmoraes.eclipselist.core.database.data.entity.RegionEntity
import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation

data class RegionWithEclipses(
    @Embedded val region: RegionEntity,
    @Relation(
        parentColumn = "regionId",
        entityColumn = "eclipseId",
        associateBy = Junction(EclipseRegionCrossRef::class)
    )
    val eclipses: List<EclipseEntity>
)
