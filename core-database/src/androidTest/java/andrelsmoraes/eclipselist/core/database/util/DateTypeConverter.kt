package andrelsmoraes.eclipselist.core.database.util

import androidx.room.TypeConverter
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class DateTypeConverter {

    @TypeConverter
    fun fromStringToLocalDate(dateAsString: String): LocalDate {
        return LocalDate.parse(dateAsString)
    }

    @TypeConverter
    fun fromLocalDateToString(localDate: LocalDate): String {
        //TODO Create a LocalDate formatter to be reused
        return localDate.format(DateTimeFormatter.ISO_LOCAL_DATE)
    }
}
