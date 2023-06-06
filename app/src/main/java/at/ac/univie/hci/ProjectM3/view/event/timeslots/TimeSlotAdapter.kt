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
import at.ac.univie.hci.ProjectM3.model.chat.AllChats
import at.ac.univie.hci.ProjectM3.model.event.Event
import at.ac.univie.hci.ProjectM3.model.event.timeslot.TimeSlot
import at.ac.univie.hci.ProjectM3.model.user.UserData
import java.time.format.DateTimeFormatter

class TimeSlotAdapter(val timeSlots: List<TimeSlot>, val event: Event) :
    RecyclerView.Adapter<TimeSlotAdapter.TimeSlotViewHolder>() {
    val eventName = event.name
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
        holder.date.text =
            timeSlots[position].begin.format(DateTimeFormatter.ofPattern("dd. MMMM yyyy"))

        holder.beginTime.text =
            timeSlots[position].begin.format(DateTimeFormatter.ofPattern("HH:mm"))

        holder.endTime.text = timeSlots[position].end.format(DateTimeFormatter.ofPattern("HH:mm"))


        holder.salary.text = String.format("%.2f €", timeSlots[position].salary)

        updateButton(holder, position)

        // updates timeslot status (graphically)
        updateTimeslotStatus(holder, position)

        //Adds/Removes applicants from timeslot applicant list and sets the takenBy value null if it contains the current user
        holder.applyCancelButton.setOnClickListener {
            if (timeSlots[position].applicants.contains(UserData.user)) {
                timeSlots[position].applicants.remove(UserData.user)
                if (timeSlots[position].takenBy != null && timeSlots[position].takenBy!!.equals(
                        UserData.user
                    )
                )
                    timeSlots[position].takenBy = null
                updateButton(holder, position)
                updateTimeslotStatus(holder, position)
            } else {
                timeSlots[position].applicants.add(UserData.user)
                if (AllChats.chats.find { chat ->
                        chat.event.equals(event) && chat.participants.any {
                            it.user.equals(
                                UserData.user
                            )
                        }
                    } == null && !event.organizer.equals(UserData.user)) {
                    AllChats.createEmptyChat(UserData.user, event)
                }
                updateButton(holder, position)
                updateTimeslotStatus(holder, position)
            }
        }
    }

    private fun updateTimeslotStatus(holder: TimeSlotAdapter.TimeSlotViewHolder, position: Int) {
        //If the timeslot has no applicants and is not taken it is vacant, otherwise display how many
        //if the timeslot is taken and is taken by the user it is accepted, otherwise it is taken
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
                statusText += " Applicant(s)"
                holder.status.text = statusText
                holder.status.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.orange
                    )
                )
            }
        else {
            if (timeSlots[position].takenBy!!.equals(UserData.user)) {
                holder.status.text = "Accepted"
                holder.status.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.purple_700
                    )
                )
            } else {
                holder.status.text = "Taken"
                holder.status.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.red
                    )
                )
            }
        }
    }

    override fun getItemCount(): Int {
        return timeSlots.size
    }

    //if the applicant or the takenBy value contains the user show cancel else show apply if not taken
    private fun updateButton(holder: TimeSlotViewHolder, position: Int) {
        if (timeSlots[position].applicants.contains(UserData.user) || (timeSlots[position].takenBy != null && timeSlots[position].equals(
                UserData.user
            ))
        ) {
            holder.applyCancelButton.text = "Cancel"
            holder.applyCancelButton.setBackgroundColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.red
                )
            )
        } else {
            if (timeSlots[position].takenBy != null)
                holder.applyCancelButton.visibility = View.INVISIBLE
            else {
                holder.applyCancelButton.text = "Apply"
                holder.applyCancelButton.setBackgroundColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.green
                    )
                )
            }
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