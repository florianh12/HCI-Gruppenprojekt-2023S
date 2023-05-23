package at.ac.univie.hci.ProjectM3.view.event.calendar

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.event.Event

/**
 * Adaptar for the whole calendar
 * Calender inspired by https://www.youtube.com/watch?v=Ba0Q-cK1fJo
 * @author Philipp Steininger
 *
 * @param dailyEvents List of daily events in the selected month
 * @param nrEmptyEntriesAtStart When month starts e.g on Thursday, the value will be 3 (Mon-Wed)
 * @param artistCalendar True, if calendar is used in the artist view. Would be done different, if we had more than 2 calendars
 */
class CalendarAdapter(
    private val dailyEvents: Map<String, List<Event>>,
    private val nrEmptyEntriesAtStart: Int,
    private val artistCalendar: Boolean
) :
    RecyclerView.Adapter<CalendarViewHolder>() {

    /**
     * Create the view holder for the day
     */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CalendarViewHolder {
        val view: View =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.calender_day, parent, false)
        view.layoutParams.height = parent.height / 6
        return CalendarViewHolder(view)
    }

    /**
     * Get the number of days to be shown. Considers the empty entries at start
     */
    override fun getItemCount(): Int {
        return dailyEvents.size + nrEmptyEntriesAtStart
    }

    /**
     * Bind the view holder to an element
     */
    override fun onBindViewHolder(holder: CalendarViewHolder, position: Int) {
        if (position < nrEmptyEntriesAtStart) {
            holder.day.text = ""
        } else {
            val mapPos = position - nrEmptyEntriesAtStart + 1
            holder.day.text = mapPos.toString()
            holder.events.adapter =
                EventCalenderDayAdapter(dailyEvents[mapPos.toString()]!!, artistCalendar)
            holder.events.layoutManager = LinearLayoutManager(holder.events.context)
        }
    }
}