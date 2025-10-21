package andrelsmoraes.eclipselist.core.database.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey

@Entity(
    primaryKeys = ["eclipseId", "regionId"],
    foreignKeys = [
        ForeignKey(
            entity = EclipseEntity::class,
            parentColumns = ["id"],
            childColumns = ["eclipseId"]
        ),
        ForeignKey(
            entity = RegionEntity::class,
            parentColumns = ["id"],
            childColumns = ["regionId"]
        )
    ]
)
data class EclipseRegionCrossRef(
    val eclipseId: String,
    val regionId: String
)
