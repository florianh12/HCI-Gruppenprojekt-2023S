package at.ac.univie.hci.ProjectM3.model.event

import android.content.Context
import android.graphics.Bitmap
import at.ac.univie.hci.ProjectM3.model.event.timeslot.TimeSlot
import at.ac.univie.hci.ProjectM3.model.eventorganizer.AllEventOrganizers
import com.github.javafaker.Faker
import com.google.android.gms.maps.model.LatLng
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.util.concurrent.TimeUnit
import kotlin.random.Random

object AllEvents {
    val events = mutableListOf<Event>()
    private val eventImages = mutableListOf<Bitmap>()
    private val fakeGenerator = Faker()
    private val eventDuration = mutableListOf<LocalDateTime>()
    private val timeSlots = mutableListOf<TimeSlot>()

    fun initialize(context: Context) {
        for (organizer in AllEventOrganizers.organizers) {
            for (i in 0 until Random.nextInt(10)) {
                val genres = mutableListOf<String>()
                calculateEventDurationAndTimeSlots()
                for (j in 0 until Random.nextInt(10))
                    genres.add(fakeGenerator.music().genre())
                events.add(
                    Event(
                        organizer,
                        eventImages[Random.nextInt(eventImages.size)],
                        fakeGenerator.funnyName().name(),
                        genres,
                        LatLng(.0, .0),
                        fakeGenerator.address().fullAddress(),
                        fakeGenerator.lorem().paragraph(Random.nextInt(5)),
                        eventDuration[0], eventDuration[1],
                        timeSlots
                    )
                )
            }
        }
    }

    fun calculateEventDurationAndTimeSlots() {
        eventDuration.clear()
        timeSlots.clear()
        val date = fakeGenerator.date().future(365, TimeUnit.DAYS)
        val hour = Random.nextInt(24)
        val minute = (Random.nextInt(2)) * 30
        val duration = Random.nextInt(2, 7)
        eventDuration.add(
            LocalDateTime.of(
                LocalDate.of(date.year, date.month, date.day),
                LocalTime.of(hour, minute)
            )
        )
        if ((hour + duration) > 23)
            eventDuration.add(
                LocalDateTime.of(
                    LocalDate.of(date.year, date.month, (date.day + 1)),
                    LocalTime.of((hour + duration - 23), minute % Random.nextInt(1, 3))
                )
            )
        else
            eventDuration.add(
                LocalDateTime.of(
                    LocalDate.of(date.year, date.month, date.day),
                    LocalTime.of((hour + duration), minute % Random.nextInt(1, 3))
                )
            )
        val offset = 1L
        while (eventDuration[1].isAfter(eventDuration[0].plusHours(offset))) {
            for (i in 0 until Random.nextInt(7)) {
                timeSlots.add(
                    TimeSlot(
                        eventDuration[0].plusHours(offset - 1),
                        eventDuration[0].plusHours(offset),
                        Random.nextInt(250),
                        mutableListOf(),
                        null
                    )
                )
            }
        }
    }
}