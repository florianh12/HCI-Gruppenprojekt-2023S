package at.ac.univie.hci.ProjectM3.model.user

import at.ac.univie.hci.ProjectM3.model.artist.AllArtists
import com.github.javafaker.Faker

object AllSavedUsers {
    var users = HashMap<String, User>()
    val fakeGenerator = Faker()

    @Synchronized
    fun initialize() {
        //Relies on pre-initialized artists to generate users from them
        for (artist in AllArtists.artists) {
            val username = fakeGenerator.name().username()
            users.put(username, User(username, artist))
        }
        println("Users done!")
    }
}