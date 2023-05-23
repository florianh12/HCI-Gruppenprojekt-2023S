package at.ac.univie.hci.ProjectM3.fragments

import android.content.Context
import android.content.Intent
import android.graphics.ImageDecoder
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.view.MenuItem
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.fragment.navArgs
import androidx.navigation.navArgs
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI.onNavDestinationSelected
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import at.ac.univie.hci.ProjectM3.BottomNavigationGraphDirections
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.SidebarNavigationGraphDirections
import at.ac.univie.hci.ProjectM3.databinding.ActivitySideBarNavigationDrawerBinding
import at.ac.univie.hci.ProjectM3.view.artist.ImagePickActivityHolder
import at.ac.univie.hci.ProjectM3.view.event.EventFragmentArgs
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView

class UserActivity : AppCompatActivity() {
    companion object {
        const val isArtistArgString = "isArtist"

        fun startActivity(context: Context, asArtist: Boolean) {
            val intent = Intent(context, UserActivity::class.java)
            val b = Bundle()
            b.putBoolean(UserActivity.isArtistArgString, asArtist)
            intent.putExtras(b)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
            context.startActivity(intent)
        }
    }

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivitySideBarNavigationDrawerBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val b: Bundle? = intent.extras
        // Activity can get started by the navController or by another activity. Check for bundle else check for navigationArgs
        val isArtist = b?.getBoolean(isArtistArgString) !!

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

        val menu = if (isArtist) R.menu.activity_main_drawer_artist else R.menu.activity_main_drawer_organizer
        navView.inflateMenu(menu)
        navView.bringToFront()

        setSupportActionBar(binding.appBarSideBarNavigationDrawer.toolbar)
        setupActionBarWithNavController(navController, appBarConfiguration)
        navView.setupWithNavController(navController)

        // setupWithNavController overwrites the navigationItemSelectedListener.
        // So this code has to be after setupWithNavController
        navView.setNavigationItemSelectedListener { item: MenuItem ->
            when (item.itemId) {
                R.id.nav_home -> {
                    val action = SidebarNavigationGraphDirections.actionNavHome(isArtist)
                    navController.navigate(action)
                    true
                }
                R.id.nav_switch -> {
                    startActivity(applicationContext, !isArtist)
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

        // navigate manually to navHome, to guarantee, that the parameter gets passed
        // Oh god, why did I just not use a global variable?
        val action = SidebarNavigationGraphDirections.actionNavHome(isArtist)
        navController.navigate(action)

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
