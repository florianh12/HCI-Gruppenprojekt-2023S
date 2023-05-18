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
import at.ac.univie.hci.ProjectM3.model.event.Event
import at.ac.univie.hci.ProjectM3.view.event.genretags.GenreTagAdapter
import at.ac.univie.hci.ProjectM3.view.event.images.EventImagePageAdapter
import at.ac.univie.hci.ProjectM3.view.event.timeslots.TimeSlotAdapter
import me.relex.circleindicator.CircleIndicator3
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Locale

class EventView(context: Context, attrs: AttributeSet, event:  Event) : CardView(context, attrs) {

    var eventName : TextView
    var date : TextView
    var begin : TextView
    var end : TextView
    var addr : TextView
    var averageSalary : TextView
    var genreTags : TextView

    init {
        LayoutInflater.from(context).inflate(R.layout.event_card_view, this, true)
        eventName = findViewById(R.id.EventName)
        date = findViewById(R.id.Date)
        begin = findViewById(R.id.BeginTime)
        end = findViewById(R.id.EndTime)
        addr = findViewById(R.id.Address)
        averageSalary = findViewById(R.id.Salary)
        genreTags = findViewById(R.id.Tags)

        setEvent(event)
    }

    private fun setEvent(event: Event) {

        eventName.text = event.name

        date.text = event.begin.toLocalDate().format(
            DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT).withLocale(
            Locale.GERMANY))

        var timeText = String()
        timeText += event.begin.hour
        timeText += ":" + event.begin.minute
        begin.text = timeText

        timeText = String()
        timeText += event.end.hour
        timeText += ":" + event.end.minute
        end.text = timeText

        addr.text = event.address

        var average = 0 as Double
        for(slot in event.timeSlots)
            average += slot.salary
        if(!event.timeSlots.isNullOrEmpty())
            average /= event.timeSlots.size

        var salaryText = String()
        salaryText += average
        salaryText += "€"
        averageSalary.text = salaryText

        var tagText = String()
        var first = true
        for (tag in event.genreTags)
            if(first) {
                tagText += tag
                first = false
            } else
                tagText += ", " + tag

        genreTags.text = tagText
    }

}