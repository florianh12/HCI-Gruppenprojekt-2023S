package at.ac.univie.hci.ProjectM3.view.search
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import at.ac.univie.hci.ProjectM3.databinding.FragmentSearchBinding
import at.ac.univie.hci.ProjectM3.view.search.SearchFragmentDirections
import at.ac.univie.hci.ProjectM3.model.event.AllEvents
import at.ac.univie.hci.ProjectM3.view.event.EventCardViewAdapter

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

        val searchResults = binding.searchResultsRecyclerView
        val adapter = EventCardViewAdapter(AllEvents.events)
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

        binding.buttonSetFilters.setOnClickListener { v: View ->
            val action = SearchFragmentDirections.actionFiltersFragment()
            v.findNavController().navigate(action)
        }

        return binding.root
    }

    // forces to filter the list again, after coming back from FiltersFragment
    override fun onResume() {
        super.onResume()

        val adapter = binding.searchResultsRecyclerView.adapter as EventCardViewAdapter
        val searchText = binding.searchboxForEvents.query.toString()
        adapter.filter(searchText)
    }
}