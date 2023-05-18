package at.ac.univie.hci.ProjectM3.controller.login

import at.ac.univie.hci.ProjectM3.model.login.LoginData
import at.ac.univie.hci.ProjectM3.view.login.LoginViewInterface

class LoginController (val loginView: LoginViewInterface) {
    fun onArtistLogin(uName: String, pass: String){
        if(LoginData.loginTable.containsKey(uName)&&LoginData.loginTable.get(uName).equals(pass)){
            loginView.artistLoginSuccess()
        }
        else{
            loginView.loginFailure()
        }
    }
    fun onOrganiserLogin(uName: String, pass: String){
        if(LoginData.loginTable.containsKey(uName)&&LoginData.loginTable.get(uName).equals(pass)){
            loginView.organiserLoginSuccess()
        }
        else{
            loginView.loginFailure()
        }
    }
}