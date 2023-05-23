package at.ac.univie.hci.ProjectM3.controller.login

import at.ac.univie.hci.ProjectM3.model.artist.Artist
import at.ac.univie.hci.ProjectM3.model.login.LoginData
import at.ac.univie.hci.ProjectM3.model.user.AllSavedUsers
import at.ac.univie.hci.ProjectM3.model.user.User
import at.ac.univie.hci.ProjectM3.view.login.RegistrationViewInterface

class RegistrationController(val regView: RegistrationViewInterface) {
    //checks if registrationData is valid and registers the new user
    fun onRegistration(uName: String, pass: String) {
        if (LoginData.loginTable.containsKey(uName)) {
            regView.registrationFailure("Username already in use")
        } else {
            LoginData.loginTable.put(uName, pass)
            val newUser = User(uName, Artist(uName))
            AllSavedUsers.users.put(uName, newUser)
            regView.registrationSuccess()
        }
    }
}