package at.ac.univie.hci.ProjectM3.view.event.timeslots

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.navigation.fragment.FragmentNavigator
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.event.AllEvents
import at.ac.univie.hci.ProjectM3.view.event.OrganiserEventFragmentArgs

class TimeslotManagementFragment : Fragment() {

    private val args: TimeslotManagementFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.timeslot_management_fragment, container, false)

        val eventId = args.eventId
        val event = AllEvents.events.firstOrNull{ event -> event.id.equals(eventId)}

        val backButton = view.findViewById<ImageButton>(R.id.manageTSBackButton)
        if(event == null)
            NavHostFragment.findNavController(this).popBackStack()
        else {
            //find all necessary views
            val titleText = view.findViewById<TextView>(R.id.manageTSTitleText)
            val recView = view.findViewById<RecyclerView>(R.id.manageTSRecView)

            titleText.text = event.name

            recView.layoutManager = LinearLayoutManager(view.context)
            recView.adapter = ManageTimeSlotAdapter(this, eventId)

        }
        backButton.setOnClickListener {
            NavHostFragment.findNavController(this).popBackStack()
        }
        return view
    }

}