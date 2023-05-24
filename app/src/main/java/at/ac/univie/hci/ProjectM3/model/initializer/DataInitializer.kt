package at.ac.univie.hci.ProjectM3.model.initializer

/**
 * @author Florian Hejze
 * */
import android.content.Context
import at.ac.univie.hci.ProjectM3.model.artist.AllArtists
import at.ac.univie.hci.ProjectM3.model.chat.AllChats
import at.ac.univie.hci.ProjectM3.model.event.AllEvents
import at.ac.univie.hci.ProjectM3.model.login.LoginData
import at.ac.univie.hci.ProjectM3.model.user.AllSavedUsers
import at.ac.univie.hci.ProjectM3.model.user.UserData

object DataInitializer {
    //orchestrates the initialistion of all data objects
    @Synchronized
    fun initializeData(context: Context) {
        if (UserData.initDone)
            return
        AllArtists.initialize(context)
        AllSavedUsers.initialize()
        LoginData.initialize()
        AllEvents.initialize(context)
        AllChats.initialize()
        UserData.initDone = true
        println("All Data has been initialized!")
    }
}