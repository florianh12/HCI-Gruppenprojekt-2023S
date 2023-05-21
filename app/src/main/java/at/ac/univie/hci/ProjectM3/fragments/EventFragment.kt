package at.ac.univie.hci.ProjectM3.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import at.ac.univie.hci.ProjectM3.databinding.FragmentEventBinding
import at.ac.univie.hci.ProjectM3.databinding.FragmentSettingsBinding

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

        println(eventId)

        return binding.root
    }
}