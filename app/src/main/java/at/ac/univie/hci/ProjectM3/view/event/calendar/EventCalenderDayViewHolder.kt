package at.ac.univie.hci.ProjectM3.view.event.calendar

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R

/**
 * View holder for the event name in the calendar
 * @author Philipp Steininger
 *
 * @param resultView The cardview of the event name
 */
class EventCalenderDayViewHolder(resultView: View) : RecyclerView.ViewHolder(resultView) {
    var event: TextView
    var view: View

    init {
        event = resultView.findViewById(R.id.eventName)
        view = resultView
    }
}