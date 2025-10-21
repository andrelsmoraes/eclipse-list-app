package andrelsmoraes.eclipselist.core.database.data.query

import andrelsmoraes.eclipselist.core.database.data.entity.EclipseEntity
import andrelsmoraes.eclipselist.core.database.data.entity.EclipseRegionCrossRef
import andrelsmoraes.eclipselist.core.database.data.entity.RegionEntity
import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation

data class EclipseWithRegions(
    @Embedded val eclipse: EclipseEntity,
    @Relation(
        parentColumn = "eclipseId",
        entityColumn = "regionId",
        associateBy = Junction(EclipseRegionCrossRef::class)
    )
    val regions: List<RegionEntity>
)
