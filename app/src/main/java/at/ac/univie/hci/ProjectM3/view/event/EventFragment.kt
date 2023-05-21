package at.ac.univie.hci.ProjectM3.view.event

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.databinding.FragmentEventBinding
import at.ac.univie.hci.ProjectM3.view.event.EventFragmentArgs
import at.ac.univie.hci.ProjectM3.model.artist.Artist
import at.ac.univie.hci.ProjectM3.model.event.Event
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
        val event = Event()
        setEvent(event)

        return binding.root
    }


    private fun setEvent(event: Event) {
        binding.EventImage.setImageBitmap(event.image)
        binding.EventName.text = event.name

        /*
        if (event.location.latitude != null && event.location.longitude != null) {
            binding.GpsLocation.setOnClickListener {
                val uri =
                    Uri.parse("geo:" + event.location.latitude + "," + event.location.longitude + "?z=15")
                val intent = Intent(Intent.ACTION_VIEW, uri)
                intent.setPackage("com.google.android.apps.maps")
                context.startActivity(intent)
            }
        } else {

        }
        */
        binding.GpsLocation.setImageDrawable(
            ContextCompat.getDrawable(
                requireContext(),
                R.drawable.location_not_found
            )
        )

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
        binding.TimeSlotRecycler.adapter = TimeSlotAdapter(event.timeSlots, event.name, Artist())
    }
}