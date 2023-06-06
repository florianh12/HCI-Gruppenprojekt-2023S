package at.ac.univie.hci.ProjectM3.view.event.timeslots

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.findNavController
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.event.AllEvents
import at.ac.univie.hci.ProjectM3.model.event.TimeSlotList
import at.ac.univie.hci.ProjectM3.view.event.OrganiserEventFragmentDirections
import at.ac.univie.hci.ProjectM3.view.event.timeslots.artistSelection.ArtistSelectionFragment
import at.ac.univie.hci.ProjectM3.view.event.timeslots.artistSelection.TimeslotHolder
import java.time.Duration
import java.time.format.DateTimeFormatter

class ManageTimeSlotAdapter(val f: Fragment, val eventId: Int) :
    RecyclerView.Adapter<ManageTimeSlotViewHolder>(), TimeSlotManagementInterface {
    private lateinit var view: View

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ManageTimeSlotViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val timeslot_row =
            layoutInflater.inflate(R.layout.timeslot_management_layout, parent, false)
        return ManageTimeSlotViewHolder(timeslot_row)
    }

    override fun getItemCount(): Int {
        val event = AllEvents.events.firstOrNull { event -> event.id.equals(eventId) }
        if (event != null)
            return event.timeSlots.size
        else
            return 0
    }

    //show the timeslot inside recyclerView
    override fun onBindViewHolder(holder: ManageTimeSlotViewHolder, position: Int) {
        view = holder.itemView
        val startTime = view.findViewById<TextView>(R.id.manageTSStartTime)
        val endTime = view.findViewById<TextView>(R.id.manageTSEndTime)
        val payment = view.findViewById<TextView>(R.id.manageTSPayment)
        val artist = view.findViewById<TextView>(R.id.manageTSArtistName)

        val artistButton = view.findViewById<Button>(R.id.manageTSArtistButton)
        val deleteButton = view.findViewById<Button>(R.id.manageTSDeleteButton)

        val event = AllEvents.events.firstOrNull { event -> event.id.equals(eventId) }

        if (event != null) {
            //writing the associated values into textViews
            startTime.text =
                event.timeSlots[position].begin.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"))
            endTime.text =
                event.timeSlots[position].end.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"))
            val pay = Math.floor(event.timeSlots[position].salary*100)/100
            payment.text = pay.toString() + '€'
            if (event.timeSlots[position].takenBy != null) {
                artist.text = event.timeSlots[position].takenBy!!.artistProfile.name
            } else {
                artist.text = "No artist selected yet"
            }
            artistButton.text = event.timeSlots[position].applicants.size.toString()+" Applicants"
            if(event.timeSlots[position].applicants.size == 1){
                artistButton.text = "1 Applicant"
            }
            //Start new fragment to choose Artist
            artistButton.setOnClickListener {
                //TimeslotHolder.timeSlot = this
                val action = TimeslotManagementFragmentDirections.actionArtistSelectionFragment(event.id, event.timeSlots[position].begin.toString())
                it.findNavController().navigate(action)
            /*val artistFragment = ArtistSelectionFragment()
                val artistBundle = Bundle()
                artistBundle.putInt("event_id", eventId)
                artistBundle.putInt("position", position)
                artistFragment.arguments = artistBundle
                val transaction = f.requireActivity().supportFragmentManager.beginTransaction()
                transaction.add(artistFragment, "")
                transaction.addToBackStack("")
                transaction.commit()*/
            }

            //Setting onClickListener so that Timeslots get deleted when clicked
            //Timeslots after get adjusted accordingly with their length retained
            deleteButton.setOnClickListener {
                val start = event.timeSlots[position].begin
                val end = event.timeSlots[position].end
                val duration = Duration.between(start, end)
                AllEvents.events.firstOrNull { event -> event.id.equals(eventId) }!!.timeSlots.removeAt(
                    position
                )
                for (tslot in TimeSlotList.timeslots) {
                    if (tslot.begin.isAfter(start)) {
                        tslot.begin = tslot.begin.minusSeconds(duration.seconds)
                        tslot.end = tslot.end.minusSeconds(duration.seconds)
                    }
                }
                notifyItemRemoved(position)
                notifyItemRangeChanged(position, TimeSlotList.timeslots.size)
            }
        }
    }

    override fun changeArtistName(name: String) {
        if (view != null) {
            val artist = view.findViewById<TextView>(R.id.manageTSArtistName)
            artist.text = name
        }
    }

    override fun updateArtists() {
        TODO("Not yet implemented")
    }

}


class ManageTimeSlotViewHolder(v: View) : RecyclerView.ViewHolder(v) {

}