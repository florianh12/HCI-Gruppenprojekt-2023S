package at.ac.univie.hci.ProjectM3.model.user

/**
 * @author Florian Hejze
 * */
import at.ac.univie.hci.ProjectM3.model.artist.AllArtists

object AllSavedUsers {
    var users = HashMap<String, User>()
    val accounts = mutableMapOf<String, String>(
        "designmaster63" to "lntovd",
        "flawlessstudent8" to "5cflhh",
        "theWildDude" to "1234",
        "icestone02" to "3stg16"
    )

    @Synchronized
    fun initialize() {
        //Relies on pre-initialized artists to generate users from them
        for ((artist, username) in AllArtists.artists.zip(accounts.keys)) {
            users.put(username, User(username, artist))
        }
        println("Users done!")
    }
}