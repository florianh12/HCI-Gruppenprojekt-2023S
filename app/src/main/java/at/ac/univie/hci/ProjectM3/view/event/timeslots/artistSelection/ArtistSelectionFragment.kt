package at.ac.univie.hci.ProjectM3.view.event.timeslots.artistSelection

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.navigation.fragment.NavHostFragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.event.AllEvents
import at.ac.univie.hci.ProjectM3.view.event.timeslots.ManageTimeSlotAdapter


class ArtistSelectionFragment : Fragment() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        //the values
        val view = inflater.inflate(R.layout.fragment_artist_selection, container, false)
        val eventId = requireArguments().getInt("event_id")
        val timeslotPos = requireArguments().getInt("position")
        //Finding all relevant views
        val titleText = view.findViewById<TextView>(R.id.artistSelectionTitle)
        val backButton = view.findViewById<ImageButton>(R.id.artistSelectionBackButton)
        val recView = view.findViewById<RecyclerView>(R.id.artistSelectionRevView)

        val event = AllEvents.events.firstOrNull{ event -> event.id.equals(eventId)}
        if(event!=null){
            titleText.text = event.name
            recView.layoutManager = LinearLayoutManager(view.context)
            recView.adapter = ArtistSelectionAdapter(this, eventId, timeslotPos)
        }
        backButton.setOnClickListener {
            NavHostFragment.findNavController(this).popBackStack()
        }


        return view
    }

}