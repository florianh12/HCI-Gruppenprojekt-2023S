package at.ac.univie.hci.ProjectM3.view.organizer.calendar

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R

class OrganizerCalendarAdapter(days: List<String>) :
    RecyclerView.Adapter<OrganizerCalendarViewHolder>() {
    var days: List<String> = days


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrganizerCalendarViewHolder {
        val view: View =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.calender_day, parent, false)
        view.layoutParams.height = parent.height / 6
        return OrganizerCalendarViewHolder(view)
    }

    override fun getItemCount(): Int {
        return days.size
    }

    override fun onBindViewHolder(holder: OrganizerCalendarViewHolder, position: Int) {
        holder.day.text = days[position]
    }
}