package andrelsmoraes.eclipselist.app.feature.eclipse.ui.list

import andrelsmoraes.eclipselist.app.feature.eclipse.R
import andrelsmoraes.eclipselist.app.feature.eclipse.domain.model.Eclipse
import andrelsmoraes.eclipselist.app.feature.eclipse.domain.model.Type
import andrelsmoraes.eclipselist.app.feature.eclipse.util.toInstant
import androidx.annotation.StringRes
import java.text.DateFormat
import java.util.Date
import java.util.UUID

data class EclipseUiItem(
    val id: UUID,
    val date: String,
    @param:StringRes val typeRes: Int
) {
    companion object {
        fun fromDomain(domain: Eclipse) =
            EclipseUiItem(
                id = domain.id,
                date = DateFormat //TODO formatter class?
                    .getDateInstance(DateFormat.LONG) //TODO locale
                    .format(Date.from(domain.date.toInstant())),
                typeRes = when (domain.type) {
                    Type.SOLAR_ANNULAR -> R.string.type_solar_annular
                    Type.SOLAR_PARTIAL -> R.string.type_solar_partial
                    Type.SOLAR_TOTAL -> R.string.type_solar_total
                    Type.LUNAR_PENUMBRAL -> R.string.type_lunar_penumbral
                    Type.LUNAR_PARTIAL -> R.string.type_lunar_partial
                    Type.LUNAR_TOTAL -> R.string.type_lunar_total
                }
            )
    }
}
