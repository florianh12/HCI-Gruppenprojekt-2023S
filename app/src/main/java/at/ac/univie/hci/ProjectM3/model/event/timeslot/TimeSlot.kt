package at.ac.univie.hci.ProjectM3.model.event.timeslot

import at.ac.univie.hci.ProjectM3.model.user.User
import java.time.LocalDateTime


data class TimeSlot(
    var begin: LocalDateTime = LocalDateTime.now(),
    var end: LocalDateTime = LocalDateTime.now(),
    val salary: Double = .0,
    val applicants: MutableList<User> = mutableListOf(),
    var takenBy: User? = null
)
