package at.ac.univie.hci.ProjectM3.controller.login

import at.ac.univie.hci.ProjectM3.model.user.AllSavedUsers
import at.ac.univie.hci.ProjectM3.view.login.LoginViewInterface

class LoginController (val loginView: LoginViewInterface) {
    //checks if logindata is contained in saved logindatasets and takes according action
    fun onArtistLogin(uName: String, pass: String){
        if(AllSavedUsers.accounts.containsKey(uName)&&AllSavedUsers.accounts.get(uName).equals(pass)){
            loginView.artistLoginSuccess()
        }
        else{
            loginView.loginFailure()
        }
    }
    //checks if logindata is contained in saved logindatasets and takes according action
    fun onOrganiserLogin(uName: String, pass: String){
        if(AllSavedUsers.accounts.containsKey(uName)&&AllSavedUsers.accounts.get(uName).equals(pass)){
            loginView.organiserLoginSuccess()
        }
        else{
            loginView.loginFailure()
        }
    }
}