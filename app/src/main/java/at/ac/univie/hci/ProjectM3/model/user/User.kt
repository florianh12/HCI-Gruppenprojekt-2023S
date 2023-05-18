package at.ac.univie.hci.ProjectM3.model.user

import at.ac.univie.hci.ProjectM3.model.artist.Artist
import at.ac.univie.hci.ProjectM3.model.eventorganizer.EventOrganizer

data class User(var username: String, val artistProfile: Artist, val eventOrganizerProfile: EventOrganizer)
