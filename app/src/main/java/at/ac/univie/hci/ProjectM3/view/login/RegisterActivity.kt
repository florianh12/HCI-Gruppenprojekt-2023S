package at.ac.univie.hci.ProjectM3.view.login

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import androidx.core.content.ContextCompat
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.controller.login.RegistrationController
import at.ac.univie.hci.ProjectM3.model.user.AllSavedUsers
import java.util.LinkedList
import at.ac.univie.hci.ProjectM3.model.user.UserData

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
        regButton.setOnClickListener{
            (contr).onRegistration(
                uNameView.text.toString(),
                passView.text.toString().trim()
            )
        }
        artistLoginButton.setOnClickListener{
            val uName = uNameView.text.toString()
            UserData.username = uName
            UserData.user = AllSavedUsers.users[uName]!!
            //Todo open next activity
        }
        organiserLoginButton.setOnClickListener{
            val uName = uNameView.text.toString()
            UserData.username = uName
            UserData.user = AllSavedUsers.users[uName]!!
            //Todo open next activity
        }
        backButton.setOnClickListener{
            finish()
        }
    }

    override fun registrationFailure(message: String) {
        val messageView = findViewById<TextView>(R.id.textViewRegMessage)
        messageView.visibility = View.VISIBLE
        messageView.setTextColor(ContextCompat.getColor(this, me.relex.circleindicator.R.color.design_default_color_error))
        messageView.text = message
    }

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
        for(view: View in viewList){
            view.visibility = View.GONE
        }
        artistLoginButton.visibility = View.VISIBLE
        organiserLoginButton.visibility = View.VISIBLE
        messageView.visibility = View.VISIBLE
        messageView.setTextColor(ContextCompat.getColor(this, me.relex.circleindicator.R.color.design_default_color_secondary_variant))
        messageView.text = "Registration successful"
    }
}