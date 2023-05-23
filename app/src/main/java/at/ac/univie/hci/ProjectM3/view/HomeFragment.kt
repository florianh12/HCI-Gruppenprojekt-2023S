package at.ac.univie.hci.ProjectM3.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.fragment.navArgs
import androidx.navigation.ui.setupWithNavController
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.databinding.FragmentHomeBinding
import at.ac.univie.hci.ProjectM3.model.user.UserData
import at.ac.univie.hci.ProjectM3.view.search.SearchFragmentDirections

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)

        val bottomBar = binding.bottomNavigationBar
        val bottomBarMenu = if (UserData.isArtist) R.menu.bottom_nav_menu_artist else R.menu.bottom_nav_menu_organizer
        bottomBar.inflateMenu(bottomBarMenu)

        val navController = (childFragmentManager.findFragmentById(R.id.nav_host_fragment_home) as NavHostFragment).navController
        bottomBar.setupWithNavController(navController)
        if (!UserData.isArtist) {
            val action = SearchFragmentDirections.actionNavigateToOrganizerStartDestination()
            navController.navigate(action)
        }

        return binding.root
    }
}