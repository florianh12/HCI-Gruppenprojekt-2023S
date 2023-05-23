package at.ac.univie.hci.ProjectM3.view.organizer.calendar

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.event.AllEvents
import at.ac.univie.hci.ProjectM3.model.event.Event
import at.ac.univie.hci.ProjectM3.model.user.UserData
import at.ac.univie.hci.ProjectM3.view.event.calendar.CalendarAdapter
import at.ac.univie.hci.ProjectM3.view.event.calendar.CalenderView
import java.time.LocalDate
import java.time.YearMonth
import kotlin.streams.toList

/**
 * Calender inspired by https://www.youtube.com/watch?v=Ba0Q-cK1fJo
 * @author Philipp Steininger
 */
class OrganizerEventView : AppCompatActivity(), CalenderView {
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
            CalendarAdapter(daysInMonth, date.withDayOfMonth(1).dayOfWeek.value - 1, false)
        val layoutManager = GridLayoutManager(applicationContext, 7)
        calender.layoutManager = layoutManager
        calender.adapter = adapter
    }


    override fun getDailyEvents(yearMonth: YearMonth?): Map<String, List<Event>> {
        val eventsInMonth = AllEvents.events.stream()
            .filter { it.organizer.username == UserData.username && YearMonth.from(it.begin) == yearMonth }
            .toList()
        return eventsInMonth.groupBy { it.begin.dayOfMonth.toString() }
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