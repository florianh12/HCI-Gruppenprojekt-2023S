package at.ac.univie.hci.ProjectM3.controller.login

import at.ac.univie.hci.ProjectM3.model.login.LoginData
import at.ac.univie.hci.ProjectM3.view.login.LoginViewInterface
import at.ac.univie.hci.ProjectM3.view.login.RegistrationViewInterface

class RegistrationController (val regView: RegistrationViewInterface) {
    fun onRegistration(uName: String, pass: String){
        if(LoginData.loginTable.containsKey(uName)){
            regView.registrationFailure("Username already in use")
        }
        else{
            LoginData.loginTable.put(uName, pass)
            regView.registrationSuccess()
        }
    }
}