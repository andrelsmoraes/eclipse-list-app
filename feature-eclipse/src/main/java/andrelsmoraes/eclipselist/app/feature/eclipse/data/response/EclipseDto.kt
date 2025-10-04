package andrelsmoraes.eclipselist.app.feature.eclipse.data.response

import java.time.LocalDate

data class EclipseDto(
    val id: String,
    val date: LocalDate,
    val type: String,
    val regionIds: List<String>
)
