package at.ac.univie.hci.ProjectM3.model.event

import android.graphics.Bitmap
import at.ac.univie.hci.ProjectM3.model.event.timeslot.TimeSlot
import at.ac.univie.hci.ProjectM3.model.eventorganizer.EventOrganizer
import com.google.android.gms.maps.model.LatLng
import java.time.LocalDateTime

data class Event(
    val organizer: EventOrganizer,
    val image: Bitmap,
    val name: String,
    val genreTags: List<String>,
    val location: LatLng,
    val address: String,
    val description: String,
    val begin: LocalDateTime,
    val end: LocalDateTime,
    val timeSlots: List<TimeSlot>
)
