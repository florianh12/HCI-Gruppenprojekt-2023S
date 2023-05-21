package at.ac.univie.hci.ProjectM3.model.event.timeslot

import at.ac.univie.hci.ProjectM3.model.artist.Artist
import java.time.LocalDateTime

data class TimeSlot(
    var begin: LocalDateTime = LocalDateTime.now(),
    var end: LocalDateTime = LocalDateTime.now(),
    val salary: Double = 0.0,
    val applicants: MutableList<Artist> = mutableListOf(),
    var takenBy: Artist? = null
) {
    init {
        applicants.add(Artist())
    }
}

