package at.ac.univie.hci.ProjectM3.view.event

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import at.ac.univie.hci.ProjectM3.databinding.FragmentEventBinding
import at.ac.univie.hci.ProjectM3.model.event.AllEvents
import at.ac.univie.hci.ProjectM3.model.event.Event
import at.ac.univie.hci.ProjectM3.model.event.timeslot.TimeSlot
import at.ac.univie.hci.ProjectM3.model.user.UserData
import at.ac.univie.hci.ProjectM3.view.event.timeslots.TimeSlotAdapter
import java.util.LinkedList

class EventFragment : Fragment() {

    val args: EventFragmentArgs by navArgs()

    private var _binding: FragmentEventBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEventBinding.inflate(inflater, container, false)

        val eventId = args.eventId
        // get event from list
        val event = AllEvents.events.find { it.id == eventId }!!
        setEvent(event, args.fromCalendar)

        return binding.root
    }

    //sets the layout values in accordance with the data received
    private fun setEvent(event: Event, fromCalendar: Boolean) {
        binding.BackButton.setOnClickListener {
            requireActivity().supportFragmentManager.popBackStack()
        }

        binding.EventImage.setImageBitmap(event.image)
        binding.EventName.text = event.name

        var genreTagsText = String()
        var first = true
        for (tag in event.genreTags)
            if (first) {
                genreTagsText += tag
                first = false
            } else
                genreTagsText += ", " + tag
        binding.GenreTags.text = genreTagsText

        binding.EventDescription.text = event.description

        var slots = event.timeSlots
        //filter the timeslots if coming from Calendar to only contain slots, for which the user has applied or got the job
        if (fromCalendar)
            slots = slots.filter { timeSlot ->
                timeSlot.applicants.contains(UserData.user) || (timeSlot.takenBy != null && timeSlot.takenBy!!.equals(
                    UserData.user
                ))
            }.toCollection(LinkedList<TimeSlot>())
        binding.TimeSlotRecycler.layoutManager = LinearLayoutManager(context)
        binding.TimeSlotRecycler.adapter =
            TimeSlotAdapter(slots, event.name)
    }
}