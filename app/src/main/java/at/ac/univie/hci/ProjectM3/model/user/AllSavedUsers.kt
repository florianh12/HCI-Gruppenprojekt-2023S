package at.ac.univie.hci.ProjectM3.model.user

import android.content.Context
import at.ac.univie.hci.ProjectM3.model.artist.AllArtists
import at.ac.univie.hci.ProjectM3.model.chat.AllChats
import at.ac.univie.hci.ProjectM3.model.event.AllEvents
import at.ac.univie.hci.ProjectM3.model.eventorganizer.AllEventOrganizers
import com.github.javafaker.Faker

object AllSavedUsers {
    var users = HashMap<String, User>()
    val fakeGenerator = Faker()

    fun initialize(context: Context) {
        AllEventOrganizers.initialize(context)
        for ((artist, organizer) in AllArtists.artists.zip(AllEventOrganizers.organizers)) {
            val username = fakeGenerator.name().username()
            users.put(username, User(username, artist, organizer))
        }
        for (event in AllEvents.events) {
            AllChats.createChatWithContent(event)
        }
    }
}