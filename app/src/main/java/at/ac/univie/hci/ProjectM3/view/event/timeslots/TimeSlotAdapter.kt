package at.ac.univie.hci.ProjectM3.view.event.timeslots

/**
 * @author Florian Hejze
 * */
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.event.timeslot.TimeSlot
import at.ac.univie.hci.ProjectM3.model.user.UserData
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Locale

class TimeSlotAdapter(val timeSlots: List<TimeSlot>, val eventName: String) :
    RecyclerView.Adapter<TimeSlotAdapter.TimeSlotViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TimeSlotAdapter.TimeSlotViewHolder {
        return TimeSlotViewHolder(
            LayoutInflater.from(parent.context).inflate(R.layout.time_slot_card_view, parent, false)
        )
    }

    override fun onBindViewHolder(holder: TimeSlotAdapter.TimeSlotViewHolder, position: Int) {
        holder.eventName.text = eventName

        //formats time as String based on LocalDateTime Library Methods
        holder.date.text = timeSlots[position].begin.toLocalDate().format(
            DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT).withLocale(
                Locale.GERMANY
            )
        )

        holder.beginTime.text =
            timeSlots[position].begin.format(DateTimeFormatter.ofPattern("HH:mm"))

        holder.endTime.text = timeSlots[position].end.format(DateTimeFormatter.ofPattern("HH:mm"))


        holder.salary.text = String.format("%.2f €", timeSlots[position].salary)

        updateButton(holder, position)

        // updates timeslot status (graphically)
        updateTimeslot(holder, position)

        //Adds/Removes applicants from timeslot applicant list
        holder.applyCancelButton.setOnClickListener {
            if (timeSlots[position].applicants.contains(UserData.user)) {
                timeSlots[position].applicants.remove(UserData.user)
                updateButton(holder, position)
                updateTimeslot(holder, position)
            } else {
                timeSlots[position].applicants.add(UserData.user)
                updateButton(holder, position)
                updateTimeslot(holder, position)
            }
        }
    }

    private fun updateTimeslot(holder: TimeSlotAdapter.TimeSlotViewHolder, position: Int) {
        if (timeSlots[position].takenBy == null)
            if (timeSlots[position].applicants.isEmpty()) {
                holder.status.text = "Vacant"
                holder.status.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.bright_green
                    )
                )
            } else {
                var statusText = String()
                statusText += timeSlots[position].applicants.size
                statusText += " Applicants"
                holder.status.text = statusText
                holder.status.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.orange
                    )
                )
            }
        else {
            holder.status.text = "Taken"
            holder.status.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.red))
        }
    }

    override fun getItemCount(): Int {
        return timeSlots.size
    }

    private fun updateButton(holder: TimeSlotViewHolder, position: Int) {
        if (timeSlots[position].applicants.contains(UserData.user)) {
            holder.applyCancelButton.text = "Cancel"
            holder.applyCancelButton.setBackgroundColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.red
                )
            )
        } else {
            holder.applyCancelButton.text = "Apply"
            holder.applyCancelButton.setBackgroundColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.green
                )
            )
        }
    }


    inner class TimeSlotViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val eventName = view.findViewById<TextView>(R.id.EventName)
        val date = view.findViewById<TextView>(R.id.Date)
        val beginTime = view.findViewById<TextView>(R.id.BeginTime)
        val endTime = view.findViewById<TextView>(R.id.EndTime)
        val salary = view.findViewById<TextView>(R.id.Salary)
        val status = view.findViewById<TextView>(R.id.SlotStatus)
        val applyCancelButton = view.findViewById<Button>(R.id.ApplyCancelButton)
    }

}