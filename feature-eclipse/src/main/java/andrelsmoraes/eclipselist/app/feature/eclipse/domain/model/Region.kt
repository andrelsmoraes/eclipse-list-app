package andrelsmoraes.eclipselist.app.feature.eclipse.domain.model

import java.util.UUID

/**
 * Data class representing a region where eclipses can be observed.
 */
data class Region(
    val id: UUID,
    val name: String,
)
