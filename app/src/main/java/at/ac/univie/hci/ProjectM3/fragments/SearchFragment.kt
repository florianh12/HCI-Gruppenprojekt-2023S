package at.ac.univie.hci.ProjectM3.fragments
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import at.ac.univie.hci.ProjectM3.databinding.FragmentSearchBinding
import at.ac.univie.hci.ProjectM3.view.event.EventCardViewAdapter
import at.ac.univie.hci.ProjectM3.view.event.EventFragmentDirections

class SearchFragment : Fragment() {
    private var _binding: FragmentSearchBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSearchBinding.inflate(inflater, container, false)

        binding.buttonNavigateToEvent.setOnClickListener { v: View ->
            val action = EventFragmentDirections.actionEventFragment(0)
            v.findNavController().navigate(action)
        }

        val searchResults = binding.searchResultsRecyclerView
        searchResults.adapter = EventCardViewAdapter()
        searchResults.layoutManager = LinearLayoutManager(this.requireContext())

        return binding.root
    }
}