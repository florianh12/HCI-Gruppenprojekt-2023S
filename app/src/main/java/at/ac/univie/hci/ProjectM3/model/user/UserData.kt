package at.ac.univie.hci.ProjectM3.model.user

import android.content.Context
import android.content.Intent
import at.ac.univie.hci.ProjectM3.view.UserActivity

object UserData {
    var username: String = ""
    lateinit var user: User
    init{}

    var isArtist: Boolean = true
}