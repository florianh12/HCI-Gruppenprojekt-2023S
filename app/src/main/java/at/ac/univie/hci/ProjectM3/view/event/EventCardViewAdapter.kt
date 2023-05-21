package at.ac.univie.hci.ProjectM3.view.event

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.event.Event
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Locale

class EventCardViewAdapter(private val allEvents: List<Event>) : RecyclerView.Adapter<EventCardViewAdapter.ViewHolder>() {
    private var filteredEvents= allEvents.toMutableList()


    object FilterLimits {
        const val SALARY_LOW = 0
        const val SALARY_HIGH = 100000
    }
    data class FilterArgs(
        val salary_low_limit: Int = FilterLimits.SALARY_LOW,
        val salary_high_limit: Int = FilterLimits.SALARY_HIGH,
        val begin: LocalDateTime? = null,
        val end: LocalDateTime? = null,
        val duration: LocalDateTime? = null,
        val genreTags: List<String> = listOf(),
        )

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val eventName : TextView
        val date : TextView
        val begin : TextView
        val end : TextView
        val addr : TextView
        val averageSalary : TextView
        val genreTags : TextView

        init {
            eventName = view.findViewById(R.id.EventName)
            date = view.findViewById(R.id.Date)
            begin = view.findViewById(R.id.BeginTime)
            end = view.findViewById(R.id.EndTime)
            addr = view.findViewById(R.id.Address)
            averageSalary = view.findViewById(R.id.Salary)
            genreTags = view.findViewById(R.id.Tags)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.event_card_view, parent, false)

        return ViewHolder(view)
    }

    override fun getItemCount() = filteredEvents.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val event = filteredEvents[position]

        holder.eventName.text = event.name

        holder.date.text = event.begin.toLocalDate().format(
            DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT).withLocale(
                Locale.GERMANY))

        holder.begin.text = event.begin.format(DateTimeFormatter.ofPattern("HH:mm"))

        holder.end.text = event.end.format(DateTimeFormatter.ofPattern("HH:mm"))

        holder.addr.text = event.address

        var average = 0.0
        for(slot in event.timeSlots)
            average += slot.salary
        if(event.timeSlots.isNotEmpty())
            average /= event.timeSlots.size

        var salaryText = String()
        salaryText += average
        salaryText += "€"
        holder.averageSalary.text = salaryText

        var tagText = String()
        var first = true
        for (tag in event.genreTags)
            if(first) {
                tagText += tag
                first = false
            } else
                tagText += ", $tag"

        holder.genreTags.text = tagText
    }

    @SuppressLint("NotifyDataSetChanged")
    fun filter(text: String): Unit {
        filteredEvents.clear()
        if (text.isEmpty())
            filteredEvents.addAll(allEvents)
        else {
            val textLowercase = text.lowercase()
            for (event in allEvents) {
                if (event.name.lowercase().contains(textLowercase))
                    filteredEvents.add(event)
            }
        }
        notifyDataSetChanged()
    }
}