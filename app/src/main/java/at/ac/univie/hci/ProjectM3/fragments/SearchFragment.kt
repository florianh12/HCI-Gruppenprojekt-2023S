package at.ac.univie.hci.ProjectM3.fragments
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.navigation.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import at.ac.univie.hci.ProjectM3.databinding.FragmentSearchBinding
import at.ac.univie.hci.ProjectM3.model.event.AllEvents
import at.ac.univie.hci.ProjectM3.model.event.Event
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

        val events = arrayListOf(
            Event(name="Dio Cane"),
            Event(name="Porco Dio"),
            Event(name="Porco Putana"),
            Event(name="Vaffanculo"),
            Event(name="Hurenskind"),
            Event(name="Wichsfresse"),
            Event(name="Fotze"),
            Event(name="Bitch"),
            Event(name="Nuttensohn"),
            Event(name="Rompecoglioni"),
        )
        val searchResults = binding.searchResultsRecyclerView
        val adapter = EventCardViewAdapter(events)
        searchResults.adapter = adapter
        searchResults.layoutManager = LinearLayoutManager(this.requireContext())

        binding.searchboxForEvents.setOnQueryTextListener(object : androidx.appcompat.widget.SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?) : Boolean {
                adapter.filter(query ?: "")
                return true;
            }

            override fun onQueryTextChange(newText: String) : Boolean {
                adapter.filter(newText)
                return true;
            }
        })

        return binding.root
    }
}