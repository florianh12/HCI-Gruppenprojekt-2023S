package at.ac.univie.hci.ProjectM3.view.event.calendar

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.findNavController
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.event.Event
import at.ac.univie.hci.ProjectM3.view.event.OrganiserEventFragmentDirections
import at.ac.univie.hci.ProjectM3.view.search.SearchFragmentDirections

/**
 * Adapter for the events on a given day in the calendar
 * @author Philipp Steininger
 *
 * @param eventsOnDay List of all events, which the are relevant to the user on the given day
 * @param artistCalendar True, if calendar is used in the artist calendar. Is necessary to link to correct page on click
 */
class EventCalenderDayAdapter(
    private val eventsOnDay: List<Event>,
    private val artistCalendar: Boolean
) :
    RecyclerView.Adapter<EventCalenderDayViewHolder>() {

    /**
     * Create the view holder with the layout
     * @param parent Parent view
     * @return The view holder
     */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EventCalenderDayViewHolder {
        return EventCalenderDayViewHolder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.calender_event_view, parent, false)
        )
    }

    /**
     * Get the number of events in the adapter
     * @return Item count
     */
    override fun getItemCount(): Int {
        return eventsOnDay.size
    }

    /**
     * Bind the view holder on the element on the given position
     * @param holder View holder
     * @param position Position in the list
     */
    override fun onBindViewHolder(holder: EventCalenderDayViewHolder, position: Int) {
        holder.event.text = eventsOnDay[position].name
        // Set the on click listener to show the detail view of the event
        holder.view.setOnClickListener { v: View ->
            val event = eventsOnDay[position]
            if (artistCalendar) {
                val action = CalendarFragmentDirections.actionEventFragment(event.id, true)
                v.findNavController().navigate(action)
            } else {
                val action = CalendarFragmentDirections.actionOrganizerEventFragment(event.id)
                v.findNavController().navigate(action)
            }
        }
    }
}