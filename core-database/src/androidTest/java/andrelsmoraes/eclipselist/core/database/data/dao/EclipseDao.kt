package andrelsmoraes.eclipselist.core.database.data.dao

import andrelsmoraes.eclipselist.core.database.data.query.EclipseWithRegions
import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction

@Dao
interface EclipseDao {

    @Transaction
    @Query("SELECT * FROM EclipseEntity")
    fun getEclipsesWithRegions(): List<EclipseWithRegions>
}