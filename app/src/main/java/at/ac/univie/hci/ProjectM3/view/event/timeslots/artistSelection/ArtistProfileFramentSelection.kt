package at.ac.univie.hci.ProjectM3.view.event.timeslots.artistSelection

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.fragment.navArgs
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.event.AllEvents
import at.ac.univie.hci.ProjectM3.view.artist.ArtistView

class ArtistProfileFramentSelection : Fragment() {

    private val args: ArtistProfileFramentSelectionArgs by navArgs()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_artist_profile_selection, container, false)

        val backButton = view.findViewById<ImageButton>(R.id.artistSelectionProfileBackButton)
        val artistView = view.findViewById<ArtistView>(R.id.artistSelectionProfileView)

        backButton.setOnClickListener {
            NavHostFragment.findNavController(this).popBackStack()
        }

        val eventId = requireArguments().getInt("event_id")
        val timeslotPos = requireArguments().getInt("position")
        val artistPos = requireArguments().getInt("artist")

        val artist = AllEvents.events.firstOrNull{ event -> event.id.equals(eventId)}!!.timeSlots[timeslotPos].applicants[artistPos]

        artistView.setArtist(artist.artistProfile)

        return view
    }

}