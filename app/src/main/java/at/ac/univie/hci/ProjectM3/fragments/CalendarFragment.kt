package at.ac.univie.hci.ProjectM3.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.databinding.FragmentCalendarBinding
import at.ac.univie.hci.ProjectM3.model.event.AllEvents
import at.ac.univie.hci.ProjectM3.model.event.Event
import at.ac.univie.hci.ProjectM3.model.user.UserData
import at.ac.univie.hci.ProjectM3.view.event.calendar.CalendarAdapter
import at.ac.univie.hci.ProjectM3.view.event.calendar.CalenderView
import java.time.LocalDate
import java.time.YearMonth
import kotlin.streams.toList

class CalendarFragment : Fragment(), CalenderView {
    private var _binding: FragmentCalendarBinding? = null
    lateinit var monthYear: TextView
    lateinit var calender: RecyclerView
    lateinit var date: LocalDate

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCalendarBinding.inflate(inflater, container, false)

        monthYear = binding.monthYear
        calender = binding.calendarArtist
        date = LocalDate.now()
        setMonth()

        binding.previousMonth.setOnClickListener {
            date = date.minusMonths(1)
            setMonth()
        }
        binding.nextMonth.setOnClickListener {
            date = date.plusMonths(1)
            setMonth()
        }

        return binding.root
    }

    private fun setMonth() {
        monthYear.text = monthYearFromDate(date)
        val daysInMonth = daysInMonth(date)

        val adapter =
            CalendarAdapter(daysInMonth, date.withDayOfMonth(1).dayOfWeek.value - 1, false)
        val layoutManager = GridLayoutManager(context, 7)
        calender.layoutManager = layoutManager
        calender.adapter = adapter
    }

    override fun getDailyEvents(yearMonth: YearMonth?): Map<String, List<Event>> {
        val eventsInMonth = AllEvents.events.stream()
            .filter { it ->
                it.timeSlots.any { it ->
                    it.takenBy?.equals(UserData.user.artistProfile.name)
                        ?: it.applicants.any { it.name == UserData.user.artistProfile.name }
                } && YearMonth.from(it.begin) == yearMonth
            }
            .toList()
        return eventsInMonth.groupBy { it.begin.dayOfMonth.toString() }
    }
}