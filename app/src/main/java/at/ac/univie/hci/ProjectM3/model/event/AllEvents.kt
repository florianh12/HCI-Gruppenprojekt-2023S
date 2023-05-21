package at.ac.univie.hci.ProjectM3.model.event

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.artist.AllArtists
import at.ac.univie.hci.ProjectM3.model.artist.Artist
import at.ac.univie.hci.ProjectM3.model.event.timeslot.TimeSlot
import at.ac.univie.hci.ProjectM3.model.user.AllSavedUsers
import com.github.javafaker.Faker
import com.google.android.gms.maps.model.LatLng
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.util.concurrent.TimeUnit
import kotlin.random.Random
import kotlin.time.Duration.Companion.days
import kotlin.time.DurationUnit

object AllEvents {
    val events = mutableListOf<Event>()
    private val eventImages = mutableListOf<Bitmap>()
    private val fakeGenerator = Faker()
    private val eventDuration = mutableListOf<LocalDateTime>()
    private val timeSlots = mutableListOf<TimeSlot>()
    private val latLngs = mutableListOf<LatLng>()

    @Synchronized
    fun initialize(context: Context) {
        eventImages.add(BitmapFactory.decodeResource(context.resources, R.drawable.event0))
        eventImages.add(BitmapFactory.decodeResource(context.resources, R.drawable.event1))
        eventImages.add(BitmapFactory.decodeResource(context.resources, R.drawable.event2))
        eventImages.add(BitmapFactory.decodeResource(context.resources, R.drawable.event3))
        eventImages.add(BitmapFactory.decodeResource(context.resources, R.drawable.event4))
        latLngs.add(LatLng(48.233231, 16.314243))
        latLngs.add(LatLng(48.144545, 16.348588))
        latLngs.add(LatLng(48.229880, 16.461026))
        latLngs.add(LatLng(48.280186, 16.392292))
        latLngs.add(LatLng(48.159391, 16.290931))
        latLngs.add(LatLng(48.133502, 16.275744))
        latLngs.add(LatLng(48.204660, 16.442337))
        latLngs.add(LatLng(47.786159, 13.044200))
        latLngs.add(LatLng(46.618701, 14.324830))
        latLngs.add(LatLng(47.270106, 11.433319))
        latLngs.add(LatLng(47.051167, 15.451524))
        latLngs.add(LatLng(47.852799, 16.541344))

        for (organizer in AllSavedUsers.users.values) {
            val limit = Random.nextInt(5)
            for (i in 0 until limit) {
                val genres = mutableListOf<String>()
                calculateEventDurationAndTimeSlots()
                val limit2 = Random.nextInt(10)
                for (j in 0 until limit2)
                    genres.add(fakeGenerator.music().genre())
                val event = Event(
                    organizer,
                    eventImages[Random.nextInt(eventImages.size)],
                    fakeGenerator.funnyName().name(),
                    genres,
                    latLngs[Random.nextInt(latLngs.size)],
                    fakeGenerator.address().fullAddress(),
                    fakeGenerator.lorem().paragraph(Random.nextInt(5)),
                    eventDuration[0], eventDuration[1],
                    timeSlots.toList()
                )
                events.add(event)

            }
        }
        println("Events done!")
    }

    @Synchronized
    private fun calculateEventDurationAndTimeSlots() {
        eventDuration.clear()
        timeSlots.clear()
        val date = fakeGenerator.date().future(365, TimeUnit.DAYS)
        val hour = Random.nextInt(24)
        val minute = (Random.nextInt(2)) * 30
        val duration = Random.nextInt(2, 7)
        val betterDate =
            LocalDate.of(date.year, (date.month + 1), date.date.days.toInt(DurationUnit.DAYS))
        eventDuration.add(
            LocalDateTime.of(
                betterDate,
                LocalTime.of(hour, minute)
            )
        )

        if ((hour + duration) > 23) {
            betterDate.dayOfMonth.plus(1)
            eventDuration.add(
                LocalDateTime.of(
                    betterDate,
                    LocalTime.of((hour + duration - 23), minute % Random.nextInt(1, 3))
                )
            )
        } else {
            eventDuration.add(
                LocalDateTime.of(
                    betterDate,
                    LocalTime.of((hour + duration), minute % Random.nextInt(1, 3))
                )
            )
        }
        var offset = 1L
        while (eventDuration[1].isAfter(eventDuration[0].plusHours(offset))) {
            for (i in 0 until Random.nextInt(7)) {
                val applicants = mutableListOf<Artist>()
                val min = Random.nextInt(AllArtists.artists.size)
                for (j in min until Random.nextInt(min, AllArtists.artists.size))
                    applicants.add(AllArtists.artists[j])
                timeSlots.add(
                    TimeSlot(
                        eventDuration[0].plusHours(offset - 1),
                        eventDuration[0].plusHours(offset),
                        Random.nextDouble(250.0),
                        applicants,
                        null
                    )
                )
            }
            offset++
        }
    }
}