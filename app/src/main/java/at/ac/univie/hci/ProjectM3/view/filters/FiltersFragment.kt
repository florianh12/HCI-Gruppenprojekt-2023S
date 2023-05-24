package at.ac.univie.hci.ProjectM3.view.filters

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import androidx.fragment.app.Fragment
import androidx.navigation.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import at.ac.univie.hci.ProjectM3.databinding.FragmentFiltersBinding

/**
 * @author David Wild
 * Fragment for selecting the filters, for the search
 */
class FiltersFragment : Fragment() {
    private var _binding: FragmentFiltersBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFiltersBinding.inflate(inflater, container, false)

        binding.buttonDateBegin.setOnClickListener(DatePickerListener(requireContext(), binding.buttonDateBegin))
        binding.buttonDateEnd.setOnClickListener(DatePickerListener(requireContext(), binding.buttonDateEnd))

        val adapter = GenreAdapter()
        binding.recyclerViewGenres.adapter = adapter
        binding.recyclerViewGenres.layoutManager = LinearLayoutManager(requireContext())

        binding.checkBoxAllGenres.setOnCheckedChangeListener() { _, checked ->
            adapter.setDisableItems(checked)
        }

        binding.buttonApply.setOnClickListener(::applyFilters)

        syncFilters()
        return binding.root
    }

    /**
     * Used to initialize the view with the right values
     */
    private fun syncFilters() {
        binding.editTextMinumumPay.setText(FilterArgs.salary_low_limit.toString())
        binding.editTextMaximumPay.setText(FilterArgs.salary_high_limit.toString())
        binding.buttonDateBegin.text = DateStringConverter.localDateTimeToString(FilterArgs.begin)
        binding.buttonDateEnd.text = DateStringConverter.localDateTimeToString(FilterArgs.end)
        binding.checkBoxAllGenres.isChecked = FilterArgs.genreTagsAllSelected
        (binding.recyclerViewGenres.adapter as GenreAdapter).setDisableItems(FilterArgs.genreTagsAllSelected)
    }

    /**
     * Gets called when the "applied Filters" - Button is clicked
     * Puts the values of the filters in the global static FilterArgs-object
     */
    private fun applyFilters(v: View) {
        // pay
        val textMinimumPay = binding.editTextMinumumPay.text.toString()
        val textMaximumPay = binding.editTextMaximumPay.text.toString()

        if (textMinimumPay.isNotEmpty())
            FilterArgs.salary_low_limit = textMinimumPay.toDouble()
        if (textMaximumPay.isNotEmpty())
            FilterArgs.salary_high_limit = textMaximumPay.toDouble()

        // date
        FilterArgs.begin = DateStringConverter.localDateTimeFromString(binding.buttonDateBegin.text.toString())
        FilterArgs.end = DateStringConverter.localDateTimeFromString(binding.buttonDateEnd.text.toString())

        // genre filters are being applied directly.
        FilterArgs.genreTagsAllSelected = binding.checkBoxAllGenres.isChecked

        // navigate back to search
        val action = FiltersFragmentDirections.actionSearchFragment()
        v.findNavController().navigate(action)
    }
}