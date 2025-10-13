package andrelsmoraes.eclipselist.app.feature.eclipse.util

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

/**
 * Convertion from [LocalDate] to [Instant] at start of day in system default time zone.
 *
 * TODO extract to a core module
 */
fun LocalDate.toInstant(): Instant = atStartOfDay(ZoneId.systemDefault()).toInstant()
