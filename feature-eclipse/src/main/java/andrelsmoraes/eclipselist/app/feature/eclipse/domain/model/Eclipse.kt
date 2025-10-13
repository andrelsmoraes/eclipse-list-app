package andrelsmoraes.eclipselist.app.feature.eclipse.domain.model

import java.time.LocalDate
import java.util.UUID

/**
 * Data class representing an eclipse event.
 */
data class Eclipse(
    val id: UUID,
    val date: LocalDate,
    val type: Type,
    val regionIds: List<UUID>,
)
