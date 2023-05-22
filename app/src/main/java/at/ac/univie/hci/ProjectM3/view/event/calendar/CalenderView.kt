package at.ac.univie.hci.ProjectM3.view.event.calendar

import at.ac.univie.hci.ProjectM3.model.event.Event
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter

/**
 * Interface implementing common methods for the calendar views
 * Calender inspired by https://www.youtube.com/watch?v=Ba0Q-cK1fJo
 * @author Philipp Steininger
 */
interface CalenderView {
    /**
     * Get a map with all events per day
     * @param date Date, which contains the selected month
     */
    fun daysInMonth(date: LocalDate): Map<String, List<Event>> {
        val yearMonth = YearMonth.from(date)
        val daysInMonth = yearMonth.lengthOfMonth()
        val dailyEvents = getDailyEvents(yearMonth)
        val dailyEventsNotNull = dailyEvents?.toMutableMap() ?: mutableMapOf()
        for (i in 1..daysInMonth) {
            dailyEventsNotNull[i.toString()] ?: kotlin.run {
                dailyEventsNotNull[i.toString()] = listOf()
            }
        }

        return dailyEventsNotNull
    }

    /**
     * Get the daily events for the given month. Has to be implemented
     * @param yearMonth Month and year for which the events are requested
     */
    fun getDailyEvents(yearMonth: YearMonth?): Map<String, List<Event>>

    /**
     * Get the formatted text for month and year
     */
    fun monthYearFromDate(date: LocalDate): String {
        val formatter: DateTimeFormatter = DateTimeFormatter.ofPattern("MMMM.yyyy")
        return date.format(formatter)
    }

}