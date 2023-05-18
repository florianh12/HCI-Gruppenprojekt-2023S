package at.ac.univie.hci.ProjectM3.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.view.calendar.CalendarView
import at.ac.univie.hci.ProjectM3.view.map.MapView
import at.ac.univie.hci.ProjectM3.view.messages.MessagesView
import at.ac.univie.hci.ProjectM3.view.search.SearchView
import com.google.android.material.bottomnavigation.BottomNavigationView

class NavigationContainer : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.navigation_container_view)

        val searchView = SearchView()
        val mapView = MapView()
        val calendarView = CalendarView()
        val messagesView = MessagesView()

        setCurrentFragment(searchView)

        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        bottomNavigationView.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.search_nav_menu_item -> setCurrentFragment(searchView)
                R.id.map_nav_menu_item -> setCurrentFragment(mapView)
                R.id.calendar_nav_menu_item -> setCurrentFragment(calendarView)
                R.id.messages_nav_menu_item -> setCurrentFragment(messagesView)
            }
            true
        }
    }

    private fun setCurrentFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction().apply {
            replace(R.id.placeholderView, fragment)
            commit()
        }
    }
}