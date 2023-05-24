package at.ac.univie.hci.ProjectM3.view.filters

import java.time.LocalDate
import java.time.LocalDateTime
import java.time.Month
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeFormatterBuilder
import java.time.temporal.ChronoField

/**
 * @author David Wild
 * Helper to convert between LocalDate and String
 */
object DateStringConverter {
    val format = "dd/MM/yyyy"

    fun localDateTimeToString(date: LocalDateTime) : String {
        val formatter = DateTimeFormatter.ofPattern(format)
        return date.format(formatter)
    }

    fun localDateTimeFromString(string: String) : LocalDateTime{
        val formatter = DateTimeFormatterBuilder()
            .appendPattern(format)
            .appendPattern("[ [HH][:mm][:ss][.SSS]]")
            .parseDefaulting(ChronoField.HOUR_OF_DAY, 0)
            .parseDefaulting(ChronoField.MINUTE_OF_HOUR, 0)
            .parseDefaulting(ChronoField.SECOND_OF_MINUTE, 0)
            .toFormatter()
        return LocalDateTime.parse(string, formatter)
    }
}