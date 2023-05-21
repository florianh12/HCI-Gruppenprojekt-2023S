package at.ac.univie.hci.ProjectM3.model.user

import at.ac.univie.hci.ProjectM3.model.artist.Artist
import at.ac.univie.hci.ProjectM3.model.eventorganizer.EventOrganizer

data class User(
    var username: String = "Username",
    val artistProfile: Artist = Artist(),
    val eventOrganizerProfile: EventOrganizer = EventOrganizer()
) {
    override fun equals(other: Any?): Boolean {
        if (other is User) {
            return this.username == other.username
        }
        if (other is String) {
            return this.username == other
        }
        return super.equals(other)
    }
}
