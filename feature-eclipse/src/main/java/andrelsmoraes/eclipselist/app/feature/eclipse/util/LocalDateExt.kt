package andrelsmoraes.eclipselist.app.feature.eclipse.util

import java.time.LocalDate
import java.time.ZoneId

//TODO extract to a core module
fun LocalDate.toInstant() = atStartOfDay(ZoneId.systemDefault()).toInstant()
