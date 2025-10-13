package andrelsmoraes.eclipselist.app.feature.eclipse.domain.mapper

import andrelsmoraes.eclipselist.app.feature.eclipse.data.response.EclipseDto
import andrelsmoraes.eclipselist.app.feature.eclipse.domain.model.Eclipse
import andrelsmoraes.eclipselist.app.feature.eclipse.domain.model.Type
import java.util.UUID

/**
 * Maps an [EclipseDto] to an [Eclipse] domain model.
 */
fun EclipseDto.toModel() = runCatching {
    Eclipse(
        id = UUID.fromString(id),
        date = date,
        type = Type.valueOf(type),
        regionIds = regionIds.map { UUID.fromString(it) },
    )
}.getOrElse { throw RuntimeException("Invalid Eclipse DTO: $this", it) }
