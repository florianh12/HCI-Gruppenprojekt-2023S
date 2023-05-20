package at.ac.univie.hci.ProjectM3.view.event

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.ImageButton
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.artist.Artist
import at.ac.univie.hci.ProjectM3.model.artist.SocialMediaPlatform
import at.ac.univie.hci.ProjectM3.model.event.Event
import at.ac.univie.hci.ProjectM3.view.event.genretags.GenreTagAdapter
import at.ac.univie.hci.ProjectM3.view.event.images.EventImagePageAdapter
import at.ac.univie.hci.ProjectM3.view.event.timeslots.TimeSlotAdapter
import me.relex.circleindicator.CircleIndicator3
import java.util.EnumMap

class EventDetailsView(context: Context, attrs: AttributeSet) : CardView(context, attrs) {
    var imageViewPager : ViewPager2
    var imageCircleIndicator : CircleIndicator3
    var eventName : TextView
    var gpsLocation : ImageButton
    var genreTagsRecycler : RecyclerView
    var eventDescription : TextView
    var timeSlotRecycler : RecyclerView


    init {
        LayoutInflater.from(context).inflate(R.layout.event_details_card_view, this, true)
        imageViewPager = findViewById(R.id.ImageViewPager)
        imageCircleIndicator = findViewById(R.id.ImageCircleIndicator)
        eventName = findViewById(R.id.EventName)
        gpsLocation = findViewById(R.id.GpsLocation)
        genreTagsRecycler = findViewById(R.id.GenreTagsRecycler)
        eventDescription = findViewById(R.id.EventDescription)
        timeSlotRecycler = findViewById(R.id.TimeSlotRecycler)

    }

    fun setEvent(event: Event) {

        imageViewPager.adapter = EventImagePageAdapter(event.images)
        imageCircleIndicator.setViewPager(imageViewPager)

        eventName.text = event.name

        if(event.location.latitude != null && event.location.longitude != null) {
            gpsLocation.setOnClickListener {
                val uri =
                    Uri.parse("geo:" + event.location.latitude + "," + event.location.longitude + "?z=15")
                val intent = Intent(Intent.ACTION_VIEW, uri)
                intent.setPackage("com.google.android.apps.maps")
                context.startActivity(intent)
            }
        } else {
            gpsLocation.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.location_not_found))
        }

        genreTagsRecycler.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL,false)
        genreTagsRecycler.adapter = GenreTagAdapter(event.genreTags)

        eventDescription.text = event.description

        timeSlotRecycler.layoutManager = LinearLayoutManager(context)
        // timeSlotRecycler.adapter = TimeSlotAdapter(event.timeSlots, event.name, myArtist)

    }

}