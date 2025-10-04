package andrelsmoraes.eclipselist.app.network.data.adapter

import com.squareup.moshi.FromJson
import com.squareup.moshi.ToJson
import java.time.LocalDate
import java.time.format.DateTimeFormatter

internal class LocalDateAdapter {

    @FromJson
    fun fromApi(localDate: String): LocalDate {
        return LocalDate.parse(localDate)
    }

    @ToJson
    fun toApi(localDate: LocalDate): String {
        return localDate.format(DateTimeFormatter.ISO_LOCAL_DATE)
    }
}
