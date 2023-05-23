package at.ac.univie.hci.ProjectM3.model.user

/**
 * @author Florian Hejze
 * */
import at.ac.univie.hci.ProjectM3.model.artist.AllArtists

object AllSavedUsers {
    var users = HashMap<String, User>()
    val usernames = mutableListOf<String>()

    init {
        usernames.add("designmaster63")
        usernames.add("flawlessstudent8")
        usernames.add("thewilddude1")
        usernames.add("icestone02")
    }

    @Synchronized
    fun initialize() {
        //Relies on pre-initialized artists to generate users from them
        for ((artist, username) in AllArtists.artists.zip(usernames)) {
            users.put(username, User(username, artist))
        }
        println("Users done!")
    }
}