package at.ac.univie.hci.ProjectM3.model.event

import android.graphics.Bitmap
import at.ac.univie.hci.ProjectM3.model.event.timeslot.TimeSlot
import com.google.android.gms.maps.model.LatLng

data class Event(val images: List<Bitmap>, val name: String, val genreTags: List<String>, val location: LatLng, val description: String, val timeSlots: List<TimeSlot>)
