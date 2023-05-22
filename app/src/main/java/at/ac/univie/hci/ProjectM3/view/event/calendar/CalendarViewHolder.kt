package at.ac.univie.hci.ProjectM3.view.event.calendar

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R

/**
 * View holder for the calendar
 * Calender inspired by https://www.youtube.com/watch?v=Ba0Q-cK1fJo
 * @author Philipp Steininger
 */
class CalendarViewHolder(resultView: View) : RecyclerView.ViewHolder(resultView) {
    var day: TextView
    var events: RecyclerView

    init {
        day = resultView.findViewById(R.id.dayText)
        events = resultView.findViewById(R.id.dailyEvents)
    }
}