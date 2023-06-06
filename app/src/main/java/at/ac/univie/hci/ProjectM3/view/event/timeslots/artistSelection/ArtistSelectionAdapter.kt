package at.ac.univie.hci.ProjectM3.view.event.timeslots.artistSelection

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.event.AllEvents
import at.ac.univie.hci.ProjectM3.model.event.timeslot.TimeSlot
import at.ac.univie.hci.ProjectM3.view.event.timeslots.TimeslotManagementFragmentDirections
import java.time.LocalDateTime

class ArtistSelectionAdapter (val f: Fragment, val eventId: Int, val startTime: LocalDateTime) : RecyclerView.Adapter<ArtistSelectionViewHolder>(){
    private lateinit var view: View

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ArtistSelectionViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val timeslot_row = layoutInflater.inflate(R.layout.artist_selection_recview, parent, false)
        return ArtistSelectionViewHolder(timeslot_row)
    }

    override fun getItemCount(): Int {
        val event = AllEvents.events.firstOrNull{ event -> event.id.equals(eventId)}
        if(event!=null) {
            var slot: TimeSlot = event.timeSlots[0]
            for(sl in event.timeSlots){
                if(sl.begin.equals(startTime))
                    slot = sl
            }
            val artists = slot.applicants
            return artists.size
        }
        else
            return 0
    }

    //show the timeslot inside recyclerView
    override fun onBindViewHolder(holder: ArtistSelectionViewHolder, position: Int) {
        view = holder.itemView
        val event = AllEvents.events.firstOrNull{ event -> event.id.equals(eventId)}

        val artistName = view.findViewById<TextView>(R.id.ArtistNameSelection)
        val img = view.findViewById<ImageView>(R.id.profileImgSelection)
        val profileButton = view.findViewById<Button>(R.id.intformationButtonArtistSelection)
        val selectButton = view.findViewById<Button>(R.id.selectArtistButton)
        if(event!=null) {
            var slot: TimeSlot = event.timeSlots[0]
            for(sl in event.timeSlots){
                if(sl.begin.equals(startTime))
                    slot = sl
            }
            val artists = slot.applicants
            val artist = artists[position]
            artistName.text = artist.artistProfile.name
            if (artist.artistProfile.profileImg != null)
                img.setImageBitmap(artist.artistProfile.profileImg)
            profileButton.setOnClickListener {
                val action = ArtistSelectionFragmentDirections.navArtistProfileFragmentSelection(artist.username)
                it.findNavController().navigate(action)
                /*val artistFragment = ArtistProfileFramentSelection()
                val artistBundle = Bundle()
                artistBundle.putInt("event_id", eventId)
                artistBundle.putInt("position", pos)
                artistBundle.putInt("artist", position)
                artistFragment.arguments=artistBundle
                val transaction  = f.requireActivity().supportFragmentManager.beginTransaction()
                transaction.add(artistFragment,"")
                transaction.addToBackStack("")
                transaction.commit()
                */
            }
            selectButton.setOnClickListener {
                //TimeslotHolder.timeSlot.changeArtistName(artist.username)
                var slot: TimeSlot = event.timeSlots[0]
                for(sl in event.timeSlots){
                    if(sl.begin.equals(startTime))
                        slot = sl
                }
                slot.takenBy = artist
                TimeslotHolder.timeSlot.updateArtists()
                NavHostFragment.findNavController(f).popBackStack()
            }
        }
    }

}


class ArtistSelectionViewHolder(v: View) : RecyclerView.ViewHolder(v) {}