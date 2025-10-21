package andrelsmoraes.eclipselist.core.database.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

@Entity
data class EclipseEntity(
    @PrimaryKey val id: String,
    @ColumnInfo val date: LocalDate,
    @ColumnInfo val type: String
)
