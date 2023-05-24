package at.ac.univie.hci.ProjectM3.view

import android.content.Context
import android.content.Intent
import android.graphics.ImageDecoder
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.view.MenuItem
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI.onNavDestinationSelected
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.databinding.ActivitySideBarNavigationDrawerBinding
import at.ac.univie.hci.ProjectM3.model.user.UserData
import at.ac.univie.hci.ProjectM3.view.artist.ImagePickActivityHolder
import com.google.android.material.navigation.NavigationView

/**
 * @author David Wild
 *  Gets started after the user logged in
 * Activity that contains the navigation Side Drawer.
 * Fragments are used for everything the user does, except for EventCreationActivity for practical reasons.
 * Fragments are needed for navigation. So we can use a Side Drawer and a Bottom Bar
 */
class UserActivity : AppCompatActivity() {

    /**
     * Helper function that starts the activity.
     * Can be started as Artist or Organizer.
     */
    companion object {
        fun startActivity(context: Context, asArtist: Boolean) {
            UserData.isArtist = asArtist
            val intent = Intent(context, UserActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
            context.startActivity(intent)
        }
    }

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivitySideBarNavigationDrawerBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySideBarNavigationDrawerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val drawerLayout: DrawerLayout = binding.drawerLayout
        val navView: NavigationView = binding.navView
        val navController =
            (supportFragmentManager.findFragmentById(R.id.nav_host_fragment_content_side_bar_navigation_drawer) as NavHostFragment).navController
        // Passing each menu ID as a set of Ids because each
        // menu should be considered as top level destinations.
        appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.nav_home, R.id.nav_profile, R.id.nav_settings
            ), drawerLayout
        )

        // artist and organizer have different items in their navigation menus
        val menu = if (UserData.isArtist) R.menu.activity_main_drawer_artist else R.menu.activity_main_drawer_organizer
        navView.inflateMenu(menu)
        navView.bringToFront()

        setSupportActionBar(binding.appBarSideBarNavigationDrawer.toolbar)
        setupActionBarWithNavController(navController, appBarConfiguration)
        navView.setupWithNavController(navController)

        // setupWithNavController overwrites the navigationItemSelectedListener.
        // So this code has to be after setupWithNavController
        navView.setNavigationItemSelectedListener { item: MenuItem ->
            when (item.itemId) {
                R.id.nav_switch -> {
                    startActivity(applicationContext, !UserData.isArtist)
                    finish()
                    true
                }
                else ->  {
                    onNavDestinationSelected(item, navController)
                    drawerLayout.closeDrawer(GravityCompat.START)
                    true
                }
            }
        }

        // Add activity launcher for changing artist profile here, because it must be done on init of the activity
        ImagePickActivityHolder.resultLauncher =
            registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
                val data = it.data
                if (it.resultCode == RESULT_OK && data != null) {
                    if (Build.VERSION.SDK_INT < 28) {
                        ImagePickActivityHolder.image =
                            MediaStore.Images.Media.getBitmap(this.contentResolver, data.data)
                    } else {
                        val source = ImageDecoder.createSource(this.contentResolver, data.data!!)
                        val image = ImageDecoder.decodeBitmap(source)
                        ImagePickActivityHolder.image = image
                    }
                }
            }
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController =
            findNavController(R.id.nav_host_fragment_content_side_bar_navigation_drawer)
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }
}
