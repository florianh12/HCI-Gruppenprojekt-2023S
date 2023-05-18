package at.ac.univie.hci.ProjectM3.view.login

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.controller.login.LoginController

class MainActivity : AppCompatActivity(), LoginViewInterface {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val uNameView = findViewById<EditText>(R.id.editTextUsername)
        val passView = findViewById<EditText>(R.id.editTextTextPassword)
        val artistButton = findViewById<Button>(R.id.ArtistLoginButton)
        val organiserButton = findViewById<Button>(R.id.OrganiserLoginButton)
        val contr = LoginController(this)
        artistButton.setOnClickListener {
            (contr).onArtistLogin(
                uNameView.text.toString(),
                passView.text.toString().trim()
            )
        }
        organiserButton.setOnClickListener {
            (contr).onArtistLogin(
                uNameView.text.toString(),
                passView.text.toString().trim()
            )
        }
    }

    override fun artistLoginSuccess() {
        val loginSucc = findViewById<TextView>(R.id.textViewLoginSuccess)
        loginSucc.visibility = View.VISIBLE
    }

    override fun organiserLoginSuccess() {
        val loginSucc = findViewById<TextView>(R.id.textViewLoginSuccess)
        loginSucc.visibility = View.VISIBLE
    }

    override fun loginFailure() {
        val loginFail = findViewById<TextView>(R.id.textViewLoginFail)
        loginFail.visibility = View.VISIBLE
    }


}