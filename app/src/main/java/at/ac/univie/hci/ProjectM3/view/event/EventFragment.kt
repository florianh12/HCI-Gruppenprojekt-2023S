package at.ac.univie.hci.ProjectM3.view.event

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import at.ac.univie.hci.ProjectM3.databinding.FragmentEventBinding
import at.ac.univie.hci.ProjectM3.view.event.EventFragmentArgs
import at.ac.univie.hci.ProjectM3.model.artist.Artist
import at.ac.univie.hci.ProjectM3.model.event.AllEvents
import at.ac.univie.hci.ProjectM3.model.event.Event
import at.ac.univie.hci.ProjectM3.model.user.UserData
import at.ac.univie.hci.ProjectM3.view.event.timeslots.TimeSlotAdapter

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
        setEvent(event)

        return binding.root
    }


    private fun setEvent(event: Event) {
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

        binding.TimeSlotRecycler.layoutManager = LinearLayoutManager(context)
        binding.TimeSlotRecycler.adapter =
            TimeSlotAdapter(event.timeSlots, event.name, UserData.user.artistProfile)
    }
}