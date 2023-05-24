package at.ac.univie.hci.ProjectM3.view.event

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment.Companion.findNavController
import androidx.navigation.fragment.navArgs
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.event.AllEvents
import at.ac.univie.hci.ProjectM3.view.event.calendar.CalendarFragmentDirections

class OrganiserEventFragment : Fragment() {
    private val args: OrganiserEventFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater!!.inflate(R.layout.activity_fragment_organiser, container, false)

        // val eventId = requireArguments().getInt("event_id")
        val eventId = args.eventId
        val event = AllEvents.events.firstOrNull{event -> event.id.equals(eventId)}
        if(event == null)
            findNavController(this).popBackStack()
        else {
            //finding all views needed
            val titleText = view.findViewById<TextView>(R.id.viewEventTitleOrganiser)
            val tagText = view.findViewById<TextView>(R.id.tagListEventViewOrganiser)
            val startTime = view.findViewById<TextView>(R.id.startTimeViewOrganiser)
            val endTime = view.findViewById<TextView>(R.id.endTimeViewOrganiser)
            val addressText = view.findViewById<TextView>(R.id.AddressTextEventViewOrganiser)
            val descText = view.findViewById<TextView>(R.id.DescriptionEventViewOrganiser)

            val imageView = view.findViewById<ImageView>(R.id.EventImageViewOrganiser)

            val timeslotButton = view.findViewById<Button>(R.id.timeSlotButtonEventViewOrganiser)
            val cancelButton = view.findViewById<Button>(R.id.cancelEventButton)

            val backButton = view.findViewById<ImageButton>(R.id.backButtonViewEventOrganiser)

            //creating strings to put into text fields
            var first = true
            var tags = ""
            for(tg in event.genreTags){
                if(!first){
                    tags+="/"
                }
                else{
                    first = false
                }
                tags+=tg
            }

            titleText.text = event.name
            tagText.text = tags
            startTime.text = event.begin.toString()
            endTime.text = event.end.toString()
            addressText.text = event.address
            descText.text = event.description

            if(event.image!=null)
                imageView.setImageBitmap(event.image)

            timeslotButton.setOnClickListener {
                val action = OrganiserEventFragmentDirections.actionTimeslotManagementFragment(event.id)
                it.findNavController().navigate(action)
                /*val tsFragment = TimeslotManagementFragment()
                val tsBundle = Bundle()
                tsBundle.putInt("event_id", eventId)
                tsFragment.arguments=tsBundle
                val transaction  = activity!!.supportFragmentManager.beginTransaction()
                transaction.add(tsFragment,"")
                transaction.addToBackStack("")
                transaction.commit()*/
            }
            cancelButton.setOnClickListener {
                val index = AllEvents.events.indexOf(event)
                AllEvents.events.removeAt(index)
                findNavController(this).popBackStack()
            }
            backButton.setOnClickListener {
                findNavController(this).popBackStack()
            }
            return view
        }
        return view
    }
}