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
import at.ac.univie.hci.ProjectM3.model.event.Event
import at.ac.univie.hci.ProjectM3.view.event.calendar.CalendarAdapter
import at.ac.univie.hci.ProjectM3.view.event.calendar.CalenderView
import java.time.LocalDate
import java.time.YearMonth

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

        monthYear = _binding!!.monthYear
        calender = _binding!!.calendarArtist
        date = LocalDate.now()
        setMonth()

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
        return mapOf()
    }

    fun artistPreviousMonthClicked(view: View) {
        date = date.minusMonths(1)
        setMonth()
    }

    fun artistNextMonthClicked(view: View) {
        date = date.plusMonths(1)
        setMonth()
    }
}