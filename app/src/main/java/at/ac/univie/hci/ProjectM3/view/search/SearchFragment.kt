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

/**
 * @author David Wild
 * Used so the artist can search for events
 */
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
        val adapter = EventCardViewAdapter { isEmpty ->
            if (isEmpty) {
                binding.listEmpty.visibility = View.VISIBLE
                searchResults.visibility = View.GONE
            } else {
                binding.listEmpty.visibility = View.GONE
                searchResults.visibility = View.VISIBLE
            }
        }
        searchResults.adapter = adapter
        searchResults.layoutManager = LinearLayoutManager(this.requireContext())

        // filter the events, when the query of the searchbox changes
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

        // navigate to filtersFragment
        binding.buttonSetFilters.setOnClickListener { v: View ->
            val action = SearchFragmentDirections.actionFiltersFragment()
            v.findNavController().navigate(action)
        }

        // Forces to filter the list.
        // this is a shitty workaround.
        adapter.filter("")

        return binding.root
    }
}