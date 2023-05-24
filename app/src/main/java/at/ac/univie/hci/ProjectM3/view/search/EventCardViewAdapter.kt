package at.ac.univie.hci.ProjectM3.view.event

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.navigation.findNavController
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.BottomNavigationGraphDirections
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.event.Event
import at.ac.univie.hci.ProjectM3.model.user.AllSavedUsers
import at.ac.univie.hci.ProjectM3.model.user.UserData
import at.ac.univie.hci.ProjectM3.view.filters.FilterArgs
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Locale

/**
 * @author David Wild
 * Adapter to display the search results as CardViews
 */
class EventCardViewAdapter(private val allEvents: List<Event>) :
    RecyclerView.Adapter<EventCardViewAdapter.ViewHolder>() {
    private var filteredEvents = allEvents.toMutableList()

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val eventName: TextView
        val date: TextView
        val begin: TextView
        val end: TextView
        val addr: TextView
        val averageSalary: TextView
        val genreTags: TextView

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
                Locale.GERMANY
            )
        )

        holder.begin.text = event.begin.format(DateTimeFormatter.ofPattern("HH:mm"))

        holder.end.text = event.end.format(DateTimeFormatter.ofPattern("HH:mm"))

        holder.addr.text = event.address

        //calculate average salary for event
        var average = 0.0
        for (slot in event.timeSlots)
            average += slot.salary
        if (event.timeSlots.isNotEmpty())
            average /= event.timeSlots.size

        holder.averageSalary.text = String.format("%.2f €", average)

        var tagText = String()
        var first = true
        for (tag in event.genreTags)
            if (first) {
                tagText += tag
                first = false
            } else
                tagText += ", $tag"

        holder.genreTags.text = tagText

        holder.itemView.setOnClickListener { v: View ->
            val action = EventFragmentDirections.actionEventFragment(event.id, false)
            v.findNavController().navigate(action)
        }
    }

    /**
     * This method needs to be called every time the filter changes and on start of the SearchFragment
     */
    @SuppressLint("NotifyDataSetChanged")
    fun filter(text: String): Unit {
        filteredEvents.clear()

        val textLowercase = text.lowercase()
        for (event in allEvents) {
            if (event.organizer == UserData.user)
                continue

            // filter date
            if (event.begin < FilterArgs.begin || event.end > FilterArgs.end)
                continue

            // filter genres
            if (!FilterArgs.genreTagsAllSelected) {
                var containsGenre = false
                for ((genre, selected) in FilterArgs.genreTags) {
                    if (!selected)
                        continue

                    if (event.genreTags.any { it.lowercase().contains(genre.lowercase()) }) {
                        containsGenre = true
                        break
                    }
                }
                if (!containsGenre && FilterArgs.genreTags.isNotEmpty())
                    continue
            }

            // filter pay
            if (event.timeSlots.any { it.salary < FilterArgs.salary_low_limit || it.salary > FilterArgs.salary_high_limit })
                continue

            // filter search text
            if (text.isEmpty() || event.name.lowercase().contains(textLowercase)) {
                filteredEvents.add(event)
            }
        }
        notifyDataSetChanged()
    }
}