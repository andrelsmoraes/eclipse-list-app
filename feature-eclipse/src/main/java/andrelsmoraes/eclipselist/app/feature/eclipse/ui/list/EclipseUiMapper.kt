package andrelsmoraes.eclipselist.app.feature.eclipse.ui.list

import andrelsmoraes.eclipselist.app.feature.eclipse.R
import andrelsmoraes.eclipselist.app.feature.eclipse.domain.model.Eclipse
import andrelsmoraes.eclipselist.app.feature.eclipse.domain.model.Type
import andrelsmoraes.eclipselist.app.feature.eclipse.ui.component.EclipseView
import andrelsmoraes.eclipselist.app.feature.eclipse.util.toInstant
import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import java.text.DateFormat
import java.util.Date
import javax.inject.Inject

/**
 * Maps [Eclipse] to [EclipseUiItem] for display in the UI.
 */
class EclipseUiMapper @Inject constructor(
    @param:ApplicationContext val context: Context
) {

    /**
     * Maps a given [eclipse] to an [EclipseUiItem].
     *
     * It formats the date to a long date string and maps the eclipse type to a localized
     * string resource. It also provides a composable icon representation of the eclipse type.
     */
    fun toUiItem(eclipse: Eclipse) =
        EclipseUiItem(
            id = eclipse.id,
            date = DateFormat
                .getDateInstance(DateFormat.LONG)
                .format(Date.from(eclipse.date.toInstant())),
            typeText = when (eclipse.type) {
                Type.SOLAR_ANNULAR -> R.string.type_solar_annular
                Type.SOLAR_PARTIAL -> R.string.type_solar_partial
                Type.SOLAR_TOTAL -> R.string.type_solar_total
                Type.LUNAR_PENUMBRAL -> R.string.type_lunar_penumbral
                Type.LUNAR_PARTIAL -> R.string.type_lunar_partial
                Type.LUNAR_TOTAL -> R.string.type_lunar_total
            }.let { context.getString(it) },
            typeIcon = { EclipseView(type = eclipse.type) }
        )
}
