package at.ac.univie.hci.ProjectM3.view.organizer.calendar

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.event.Event
import at.ac.univie.hci.ProjectM3.model.event.UserDateEventHolder
import at.ac.univie.hci.ProjectM3.model.user.UserData
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter

/**
 * Calender inspired by https://www.youtube.com/watch?v=Ba0Q-cK1fJo
 */
class OrganizerEventView : AppCompatActivity() {
    lateinit var monthYear: TextView
    lateinit var calender: RecyclerView
    lateinit var date: LocalDate
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_organizer_event_view)
        monthYear = findViewById(R.id.monthYear)
        calender = findViewById(R.id.calendar_organizer)
        date = LocalDate.now()
        setMonth()
    }

    private fun setMonth() {
        monthYear.text = monthYearFromDate(date)
        val daysInMonth = daysInMonth(date)

        val adapter =
            OrganizerCalendarAdapter(daysInMonth, date.withDayOfMonth(1).dayOfWeek.value - 1)
        val layoutManager = GridLayoutManager(applicationContext, 7)
        calender.layoutManager = layoutManager
        calender.adapter = adapter
    }

    private fun daysInMonth(date: LocalDate): Map<String, List<Event>> {
        val yearMonth = YearMonth.from(date)
        val daysInMonth = yearMonth.lengthOfMonth()
        val dailyEvents = UserDateEventHolder.events[UserData.username]?.filterKeys {
            YearMonth.from(it) == yearMonth
        }?.mapKeys { it.key.dayOfMonth.toString() }
        val dailyEventsNotNull = dailyEvents?.toMutableMap() ?: mutableMapOf()
        for (i in 1..daysInMonth) {
            dailyEventsNotNull[i.toString()] ?: kotlin.run {
                dailyEventsNotNull[i.toString()] = listOf()
            }
        }

        return dailyEventsNotNull
    }

    private fun monthYearFromDate(date: LocalDate): String {
        val formatter: DateTimeFormatter = DateTimeFormatter.ofPattern("MMMM.yyyy")
        return date.format(formatter)
    }

    fun previousMonthClicked(view: View) {
        date = date.minusMonths(1)
        setMonth()
    }

    fun nextMonthClicked(view: View) {
        date = date.plusMonths(1)
        setMonth()
    }
}