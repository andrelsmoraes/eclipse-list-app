package andrelsmoraes.eclipselist.core.database.data.dao

import andrelsmoraes.eclipselist.core.database.data.query.EclipseWithRegions
import andrelsmoraes.eclipselist.core.database.data.query.RegionWithEclipses
import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction

@Dao
interface RegionDao {

    @Transaction
    @Query("SELECT * FROM RegionEntity")
    fun getRegionsWithEclipse(): List<RegionWithEclipses>

    @Transaction
    @Query("SELECT * FROM RegionEntity WHERE id = :regionId")
    fun getRegionWithEclipse(regionId: String): RegionWithEclipses?
}
