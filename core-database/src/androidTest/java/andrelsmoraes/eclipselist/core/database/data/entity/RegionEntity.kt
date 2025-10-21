package andrelsmoraes.eclipselist.core.database.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class RegionEntity(
    @PrimaryKey val id: String,
    @ColumnInfo val name: String
)
