package at.ac.univie.hci.ProjectM3.model.event

/**
 * @author Florian Hejze, David Wild
 * */
import android.graphics.Bitmap
import at.ac.univie.hci.ProjectM3.model.event.timeslot.TimeSlot
import at.ac.univie.hci.ProjectM3.model.user.User
import java.time.LocalDateTime
import java.util.LinkedList

data class Event(
    val organizer: User,
    val image: Bitmap? = null,
    val name: String = "EventName",
    val genreTags: List<String> = listOf(),
    val address: String = "Address",
    val description: String = "DescriptionContent",
    val begin: LocalDateTime = LocalDateTime.now(),
    val end: LocalDateTime = LocalDateTime.now(),
    val timeSlots: LinkedList<TimeSlot> = LinkedList<TimeSlot>(),
) {
    val id: Int = counter++

    companion object {
        var counter = 0
    }

    override fun equals(other: Any?): Boolean {
        if(other is Event){
            return id == other.id
        }
        else {
            return super.equals(other)
        }
    }
}
