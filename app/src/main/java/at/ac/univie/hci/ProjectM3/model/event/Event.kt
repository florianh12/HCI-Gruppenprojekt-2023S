package at.ac.univie.hci.ProjectM3.model.event

import android.graphics.Bitmap
import at.ac.univie.hci.ProjectM3.model.event.timeslot.TimeSlot
import at.ac.univie.hci.ProjectM3.model.eventorganizer.EventOrganizer
import com.google.android.gms.maps.model.LatLng
import java.time.LocalDateTime

data class Event(
    val organizer: EventOrganizer = EventOrganizer(),
    val image: Bitmap? = null,
    val name: String = "EventName",
    val genreTags: List<String> = listOf(),
    //val location: LatLng = LatLng(0.0, 0.0),
    val address: String = "Address",
    val description: String = "DescriptionContent",
    val begin: LocalDateTime = LocalDateTime.now(),
    val end: LocalDateTime = LocalDateTime.now(),
    val timeSlots: List<TimeSlot> = listOf(TimeSlot())
)
