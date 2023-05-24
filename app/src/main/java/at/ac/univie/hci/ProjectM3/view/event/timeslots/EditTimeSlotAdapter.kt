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

class EditTimeSlotAdapter : RecyclerView.Adapter<EditTimeSlotViewHolder>() {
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
<<<<<<< HEAD
        startTime.text = TimeSlotList.timeslots[position].begin.format(
            DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG).withLocale(
                Locale.GERMANY
            )
        )
        endTime.text = TimeSlotList.timeslots[position].end.format(
            DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG).withLocale(
                Locale.GERMANY
            )
        )
=======
        startTime.text =
            TimeSlotList.timeslots[position].begin.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"))
        endTime.text =
            TimeSlotList.timeslots[position].end.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"))
>>>>>>> 99f187bfaa53028db2de00249d5c0fbe8a88f6fd
        payment.text = TimeSlotList.timeslots[position].salary.toString() + '€'

        //Setting onClickListener so that Timeslots get deleted when clicked
        //Timeslots after get adjusted accordingly with their length retained
        deleteButton.setOnClickListener {
            val start = TimeSlotList.timeslots[position].begin
            val end = TimeSlotList.timeslots[position].end
            val duration = Duration.between(start, end)
            TimeSlotList.timeslots.removeAt(position)
            for (tslot in TimeSlotList.timeslots) {
                if (tslot.begin.isAfter(start)) { //HAWI TIME SLOTS SIND FACKIN ZEITSPANNEN WILLST DU FACKIN AUFPASSEN DASS LEUTE KEINEN BLÖDSINN DA REINSCHREIBEN UND TIMSLOTS ÜBERLAPPEN ODER WAS SO FUNKTIONIERT DAS NICHT
                    //DAS WARAT NULL FUCKIN BENUTZERFREUNDLICH
                    //WENN WIR STARTDATUM ÄNDERN MÜSSEN WIR DIE ZEITSLOTS ÜBRIGENS AUCH ÄNDERN KÖNNEN
                    //SCHREIB MEIN FACKIN CODE NICHT UM, OHNE MICH ZU BEFRAGEN ODER ES MIR ZUMINDEST ZU SAGEN WTF
                    //OIDA
                    //außerdem hätt ma kommentare lesen können, da wirds eig. halbwegs erklärt
                    tslot.begin = tslot.begin.minusSeconds(duration.seconds)
                    tslot.end = tslot.end.minusSeconds(duration.seconds)
                }
            }
            notifyItemRemoved(position)
            notifyItemRangeChanged(position, TimeSlotList.timeslots.size)
        }
    }

}


class EditTimeSlotViewHolder(v: View) : RecyclerView.ViewHolder(v) {

}