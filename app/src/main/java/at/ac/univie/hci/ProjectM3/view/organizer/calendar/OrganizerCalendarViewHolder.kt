package at.ac.univie.hci.ProjectM3.view.organizer.calendar

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R

class OrganizerCalendarViewHolder(resultView: View) : RecyclerView.ViewHolder(resultView) {
    var day: TextView
    var events: RecyclerView

    init {
        day = resultView.findViewById(R.id.dayText)
        events = resultView.findViewById(R.id.dailyEvents)
    }
}