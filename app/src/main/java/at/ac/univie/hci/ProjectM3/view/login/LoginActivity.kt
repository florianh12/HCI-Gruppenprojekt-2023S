package at.ac.univie.hci.ProjectM3.view.login

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.controller.login.LoginController
import at.ac.univie.hci.ProjectM3.fragments.SideBarNavigationDrawer
import at.ac.univie.hci.ProjectM3.model.initializer.DataInitializer
import at.ac.univie.hci.ProjectM3.model.login.LoginData
import at.ac.univie.hci.ProjectM3.model.user.AllSavedUsers
import at.ac.univie.hci.ProjectM3.model.user.UserData
import at.ac.univie.hci.ProjectM3.view.organizer.calendar.OrganizerEventView

class LoginActivity : AppCompatActivity(), LoginViewInterface {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        DataInitializer.initializeData(this)
        //prints all usernames into logcat for testing purposes
        LoginData.loginTable.forEach { user ->
            println("Usrname: " + user.key + " Password: " + user.value)
        }
        Thread.sleep(2000)
        setContentView(R.layout.activity_login)
        val uNameView = findViewById<EditText>(R.id.editTextUsername)
        val passView = findViewById<EditText>(R.id.editTextTextPassword)
        val artistButton = findViewById<Button>(R.id.ArtistLoginButton)
        val organiserButton = findViewById<Button>(R.id.OrganiserLoginButton)
        val registerButton = findViewById<Button>(R.id.RegisterButton)
        val contr = LoginController(this)
        //logging in as an artist
        artistButton.setOnClickListener {
            //controller will check if logindata is valid and take according measures
            (contr).onArtistLogin(
                uNameView.text.toString(),
                passView.text.toString().trim()
            )
        }
        //logging in as an organiser
        organiserButton.setOnClickListener {
            //controller will check if logindata is valid and take according measures
            (contr).onOrganiserLogin(
                uNameView.text.toString(),
                passView.text.toString().trim()
            )
        }
        //User wants to register a new user, starts the register Activity
        registerButton.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }

    //Logging in as an artist worked, starts next activity
    override fun artistLoginSuccess() {
        val loginSucc = findViewById<TextView>(R.id.textViewLoginSuccess)
        loginSucc.visibility = View.VISIBLE
        val uNameView = findViewById<EditText>(R.id.editTextUsername)
        val uName = uNameView.text.toString()
        UserData.username = uName
        UserData.user = AllSavedUsers.users[uName]!!

        val intent = Intent(this, SideBarNavigationDrawer::class.java)
        startActivity(intent)
    }

    //Logging in as an organiser worked, starts next activity
    override fun organiserLoginSuccess() {
        val loginSucc = findViewById<TextView>(R.id.textViewLoginSuccess)
        loginSucc.visibility = View.VISIBLE
        val uNameView = findViewById<EditText>(R.id.editTextUsername)
        val uName = uNameView.text.toString()
        UserData.username = uName
        UserData.user = AllSavedUsers.users[uName]!!
        //Todo open next activity
        val intent = Intent(this, OrganizerEventView::class.java)
        startActivity(intent)
    }

    //Logging in failed
    override fun loginFailure() {
        val loginFail = findViewById<TextView>(R.id.textViewLoginFail)
        loginFail.visibility = View.VISIBLE
    }
}