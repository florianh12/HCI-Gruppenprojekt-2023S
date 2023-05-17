package at.ac.univie.hci.ProjectM3.model.event.timeslot

import at.ac.univie.hci.ProjectM3.model.artist.Artist
import java.time.LocalDateTime

data class TimeSlot(val begin: LocalDateTime, val end: LocalDateTime, val salary: Int, val applicants: MutableList<Artist>, var takenBy: Artist)