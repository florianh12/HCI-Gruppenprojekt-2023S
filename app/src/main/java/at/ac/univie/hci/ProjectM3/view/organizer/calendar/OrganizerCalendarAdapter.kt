package at.ac.univie.hci.ProjectM3.view.organizer.calendar

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.event.Event
import at.ac.univie.hci.ProjectM3.view.organizer.calendar.event.EventCalenderDayAdapter

class OrganizerCalendarAdapter(
    private val dailyEvents: Map<String, List<Event>>,
    private val nrEmptyEntriesAtStart: Int
) :
    RecyclerView.Adapter<OrganizerCalendarViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrganizerCalendarViewHolder {
        val view: View =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.calender_day, parent, false)
        view.layoutParams.height = parent.height / 6
        val holder = OrganizerCalendarViewHolder(view)
        return holder
    }

    override fun getItemCount(): Int {
        return dailyEvents.size + nrEmptyEntriesAtStart
    }

    override fun onBindViewHolder(holder: OrganizerCalendarViewHolder, position: Int) {
        if (position < nrEmptyEntriesAtStart) {
            holder.day.text = ""
        } else {
            val mapPos = position - nrEmptyEntriesAtStart + 1
            holder.day.text = mapPos.toString()
            holder.events.adapter = EventCalenderDayAdapter(dailyEvents[mapPos.toString()]!!)
            holder.events.layoutManager = LinearLayoutManager(holder.events.context)
        }
    }
}