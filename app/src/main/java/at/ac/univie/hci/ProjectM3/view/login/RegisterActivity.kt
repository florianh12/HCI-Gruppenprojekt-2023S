package at.ac.univie.hci.ProjectM3.view.login

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.controller.login.RegistrationController
import at.ac.univie.hci.ProjectM3.fragments.SideBarNavigationDrawer
import at.ac.univie.hci.ProjectM3.model.user.AllSavedUsers
import at.ac.univie.hci.ProjectM3.model.user.User
import at.ac.univie.hci.ProjectM3.model.user.UserData
import java.util.LinkedList

class RegisterActivity : AppCompatActivity(), RegistrationViewInterface {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)
        val uNameView = findViewById<EditText>(R.id.editTextUNameRegister)
        val passView = findViewById<EditText>(R.id.editTextTextPasswordReg)
        val regButton = findViewById<Button>(R.id.RegButtonReg)
        val artistLoginButton = findViewById<Button>(R.id.buttonArtistLoginReg)
        val organiserLoginButton = findViewById<Button>(R.id.buttonOrganiserLoginReg)
        val backButton = findViewById<ImageButton>(R.id.backButtonRegister)
        val contr = RegistrationController(this)
        //clicked if user wants to register with given values, controller takes according action
        regButton.setOnClickListener {
            (contr).onRegistration(
                uNameView.text.toString(),
                passView.text.toString().trim()
            )
        }
        //if user is registered they can log in with this new data as either artist or organiser
        artistLoginButton.setOnClickListener {
            val uName = uNameView.text.toString()
            UserData.username = uName
            UserData.user = User(username=uName)
            UserData.user = AllSavedUsers.users[uName]!!
            //Todo open next activity
            val intent = Intent(this, SideBarNavigationDrawer::class.java)
            startActivity(intent)
        }
        organiserLoginButton.setOnClickListener {
            val uName = uNameView.text.toString()
            UserData.username = uName
            UserData.user = AllSavedUsers.users[uName]!!
            //Todo open next activity
        }
        //button to leave activity
        backButton.setOnClickListener {
            finish()
        }
    }

    //used if registration failed
    override fun registrationFailure(message: String) {
        val messageView = findViewById<TextView>(R.id.textViewRegMessage)
        messageView.visibility = View.VISIBLE
        messageView.setTextColor(ContextCompat.getColor(this, R.color.registration_failure))
        messageView.text = message
    }

    //used if registration worked
    override fun registrationSuccess() {
        val viewList = LinkedList<View>()
        viewList.add(findViewById<EditText>(R.id.editTextUNameRegister))
        viewList.add(findViewById<EditText>(R.id.editTextTextPasswordReg))
        viewList.add(findViewById<Button>(R.id.RegButtonReg))
        viewList.add(findViewById<TextView>(R.id.textViewUNameReg))
        viewList.add(findViewById<TextView>(R.id.textViewPassReg))
        val artistLoginButton = findViewById<Button>(R.id.buttonArtistLoginReg)
        val organiserLoginButton = findViewById<Button>(R.id.buttonOrganiserLoginReg)
        val messageView = findViewById<TextView>(R.id.textViewRegMessage)
        //making all now needless views invisible and showing only the new possible buttons
        for (view: View in viewList) {
            view.visibility = View.GONE
        }
        artistLoginButton.visibility = View.VISIBLE
        organiserLoginButton.visibility = View.VISIBLE
        messageView.visibility = View.VISIBLE
        messageView.setTextColor(ContextCompat.getColor(this, R.color.registration_success))
        messageView.text = "Registration successful"
    }
}