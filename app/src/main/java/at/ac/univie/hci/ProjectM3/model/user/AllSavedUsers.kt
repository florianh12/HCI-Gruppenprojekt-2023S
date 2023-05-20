package at.ac.univie.hci.ProjectM3.model.user

import at.ac.univie.hci.ProjectM3.model.artist.AllArtists
import at.ac.univie.hci.ProjectM3.model.eventorganizer.AllEventOrganizers
import com.github.javafaker.Faker

object AllSavedUsers {
    var users = HashMap<String, User>()
    val fakeGenerator = Faker()

    init {
        for ((artist, organizer) in AllArtists.artists.zip(AllEventOrganizers.organizers)) {
            users.put(artist.name, User(fakeGenerator.name().username(), artist, organizer))
        }
    }
}