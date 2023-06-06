package at.ac.univie.hci.ProjectM3.view.event.timeslots

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.event.TimeSlotList
import java.time.Duration
import java.time.format.DateTimeFormatter

class EditTimeSlotAdapter(val inter :  TimeSlotCreationInterface) : RecyclerView.Adapter<EditTimeSlotViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EditTimeSlotViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val timeslot_row = layoutInflater.inflate(R.layout.timeslot_edit, parent, false)
        return EditTimeSlotViewHolder(timeslot_row)
    }

    override fun getItemCount(): Int {
        return TimeSlotList.timeslots.size
    }

    //show the timeslot inside recyclerView
    override fun onBindViewHolder(holder: EditTimeSlotViewHolder, position: Int) {
        val view = holder.itemView
        val startTime = view.findViewById<TextView>(R.id.timeslotStartEditTS)
        val endTime = view.findViewById<TextView>(R.id.timeslotEndEditTS)
        val payment = view.findViewById<TextView>(R.id.paymentTextEditTS)
        val deleteButton = view.findViewById<Button>(R.id.deleteButtonEditTS)

        //writing the associated values into textViews
        startTime.text =
            TimeSlotList.timeslots[position].begin.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"))
        endTime.text =
            TimeSlotList.timeslots[position].end.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"))
        payment.text = (Math.floor(TimeSlotList.timeslots[position].salary*100)/100).toString() + '€'

        //Setting onClickListener so that Timeslots get deleted when clicked
        //Timeslots after get adjusted accordingly with their length retained
        deleteButton.setOnClickListener {
            val start = TimeSlotList.timeslots[position].begin
            val end = TimeSlotList.timeslots[position].end
            val duration = Duration.between(start, end)
            TimeSlotList.timeslots.removeAt(position)
            for (tslot in TimeSlotList.timeslots) {
                if (tslot.begin.isAfter(start)) {
                    tslot.begin = tslot.begin.minusSeconds(duration.seconds)
                    tslot.end = tslot.end.minusSeconds(duration.seconds)
                }
            }
            notifyItemRemoved(position)
            notifyItemRangeChanged(position, TimeSlotList.timeslots.size)
            inter.updateCurrentMaxTime(duration.seconds)
        }
    }

}


class EditTimeSlotViewHolder(v: View) : RecyclerView.ViewHolder(v) {

}