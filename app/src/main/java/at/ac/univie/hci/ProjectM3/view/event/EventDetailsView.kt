package at.ac.univie.hci.ProjectM3.view.event

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.artist.Artist
import at.ac.univie.hci.ProjectM3.model.event.Event
import at.ac.univie.hci.ProjectM3.view.event.timeslots.TimeSlotAdapter

class EventDetailsView(
    context: Context,
    attrs: AttributeSet,
    event: Event,
    private val myArtist: Artist
) : CardView(context, attrs) {
    var image: ImageView
    var eventName: TextView
    var genreTags: TextView
    var eventDescription: TextView
    var timeSlotRecycler: RecyclerView

    init {
        LayoutInflater.from(context).inflate(R.layout.event_details_card_view, this, true)
        image = findViewById(R.id.EventImage)
        eventName = findViewById(R.id.EventName)
        genreTags = findViewById(R.id.GenreTags)
        eventDescription = findViewById(R.id.EventDescription)
        timeSlotRecycler = findViewById(R.id.TimeSlotRecycler)

        setEvent(event)
    }

    private fun setEvent(event: Event) {

        image.setImageBitmap(event.image)

        eventName.text = event.name

        var genreTagsText = String()
        var first = true

        for (tag in event.genreTags)
            if (first) {
                genreTagsText += tag
                first = false
            } else
                genreTagsText += ", " + tag

        genreTags.text = genreTagsText

        eventDescription.text = event.description

        timeSlotRecycler.layoutManager = LinearLayoutManager(context)
        timeSlotRecycler.adapter = TimeSlotAdapter(event.timeSlots, event.name, myArtist)

    }

}