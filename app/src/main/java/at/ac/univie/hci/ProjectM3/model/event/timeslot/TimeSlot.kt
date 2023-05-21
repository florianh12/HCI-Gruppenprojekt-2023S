package at.ac.univie.hci.ProjectM3.model.event.timeslot

import at.ac.univie.hci.ProjectM3.model.artist.Artist
import java.time.LocalDateTime

<<<<<<< HEAD
data class TimeSlot(val begin: LocalDateTime, val end: LocalDateTime, val salary: Double, val applicants: MutableList<Artist>, var takenBy: Artist?)
=======
data class TimeSlot(
    val begin: LocalDateTime = LocalDateTime.now(),
    val end: LocalDateTime = LocalDateTime.now(),
    val salary: Int = 0,
    val applicants: MutableList<Artist> = mutableListOf(),
    var takenBy: Artist? = null
) {
    init {
        applicants.add(Artist())
    }
}
>>>>>>> fbc3e93900fa5334ae578c18fccfc5b2c25baa91
