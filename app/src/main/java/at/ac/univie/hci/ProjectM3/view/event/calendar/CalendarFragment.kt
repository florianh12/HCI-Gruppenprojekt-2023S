package at.ac.univie.hci.ProjectM3.view.event.calendar

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.View.GONE
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.databinding.FragmentCalendarBinding
import at.ac.univie.hci.ProjectM3.model.event.AllEvents
import at.ac.univie.hci.ProjectM3.model.event.Event
import at.ac.univie.hci.ProjectM3.model.user.UserData
import at.ac.univie.hci.ProjectM3.view.event.EventCreationActivity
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

        if (UserData.isArtist)
            binding.addEventButton.visibility = GONE
        else {
            binding.addEventButton.setOnClickListener {
                val intent = Intent(requireContext(), EventCreationActivity::class.java)
                this.startActivity(intent)
            }
        }

        return binding.root
    }

    private fun setMonth() {
        monthYear.text = monthYearFromDate(date)
        val daysInMonth = daysInMonth(date)

        val adapter =
            CalendarAdapter(daysInMonth, date.withDayOfMonth(1).dayOfWeek.value - 1, UserData.isArtist)
        val layoutManager = GridLayoutManager(context, 7)
        calender.layoutManager = layoutManager
        calender.adapter = adapter
    }

    override fun getDailyEvents(yearMonth: YearMonth?): Map<String, List<Event>> {
        val eventsInMonth = AllEvents.events.stream()
            .filter { it ->
                it.timeSlots.any { it ->
                    it.takenBy?.equals(UserData.user)
                        ?: it.applicants.any { it == UserData.user }
                } && YearMonth.from(it.begin) == yearMonth
            }
            .toList()
        return eventsInMonth.groupBy { it.begin.dayOfMonth.toString() }
    }
}