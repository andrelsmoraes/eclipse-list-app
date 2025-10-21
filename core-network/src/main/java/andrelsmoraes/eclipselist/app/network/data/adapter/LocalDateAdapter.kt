package andrelsmoraes.eclipselist.app.network.data.adapter

import com.squareup.moshi.FromJson
import com.squareup.moshi.ToJson
import java.time.LocalDate
import java.time.format.DateTimeFormatter

/**
 * Moshi adapter to convert between [LocalDate] and its ISO-8601 string representation.
 */
internal class LocalDateAdapter {

    @FromJson
    fun fromApi(localDate: String): LocalDate {
        return LocalDate.parse(localDate)
    }

    @ToJson
    fun toApi(localDate: LocalDate): String {
        //TODO Create a LocalDate formatter to be reused
        return localDate.format(DateTimeFormatter.ISO_LOCAL_DATE)
    }
}
