package at.ac.univie.hci.ProjectM3.model.event

/**
 * @author Florian Hejze
 * */
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.event.timeslot.TimeSlot
import at.ac.univie.hci.ProjectM3.model.user.AllSavedUsers
import at.ac.univie.hci.ProjectM3.model.user.User
import at.ac.univie.hci.ProjectM3.view.filters.FilterArgs
import com.github.javafaker.Faker
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId
import java.util.LinkedList
import java.util.concurrent.TimeUnit
import kotlin.random.Random

object AllEvents {
    val events = mutableListOf<Event>()
    private val eventImages = mutableListOf<Bitmap>()
    private val fakeGenerator = Faker()
    private val eventDuration = mutableListOf<LocalDateTime>()
    private val timeSlots = LinkedList<TimeSlot>()

    init {
    }

    @Synchronized
    fun initialize(context: Context) {
        //load event pictures as bitmaps
        eventImages.add(BitmapFactory.decodeResource(context.resources, R.drawable.event0))
        eventImages.add(BitmapFactory.decodeResource(context.resources, R.drawable.event1))
        eventImages.add(BitmapFactory.decodeResource(context.resources, R.drawable.event2))
        eventImages.add(BitmapFactory.decodeResource(context.resources, R.drawable.event3))
        eventImages.add(BitmapFactory.decodeResource(context.resources, R.drawable.event4))

        //create events with pre-initialized users as organizers
        for (organizer in AllSavedUsers.users.values) {
            val limit = Random.nextInt(1, 6)
            for (i in 1 until limit) {
                val genres = mutableListOf<String>()
                calculateEventDurationAndTimeSlots(organizer)

                val limit2 = Random.nextInt(10)
                for (j in 0 until limit2) {
                    val genre =
                        FilterArgs.FilterConsts.GENRES[Random.nextInt(FilterArgs.FilterConsts.GENRES.size)]
                    if (!genres.contains(genre))
                        genres.add(genre)
                }
                val event = Event(
                    organizer,
                    eventImages[Random.nextInt(eventImages.size)],
                    fakeGenerator.funnyName().name(),
                    genres,
                    fakeGenerator.address().streetAddress(),
                    fakeGenerator.lorem().paragraph(Random.nextInt(5)),
                    eventDuration[0], eventDuration[1],
                    timeSlots
                )
                if (event.begin.dayOfMonth != 30 && event.begin.monthValue != 7) {
                    events.add(event)
                }
            }
        }
        addJulyEvent()
        println("Events done!")
    }


    //function calculates event boundries and generates timeslots from them
    @Synchronized
    private fun calculateEventDurationAndTimeSlots(organizer: User) {
        //resets instance variables
        eventDuration.clear()
        timeSlots.clear()
        //generates begin and end date/time
        val date = fakeGenerator.date().future(30, TimeUnit.DAYS)
        val hour = Random.nextInt(24)
        val minute = (Random.nextInt(2)) * 30
        val duration = Random.nextInt(2, 7)
        val betterDate =
            date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate()
        eventDuration.add(
            LocalDateTime.of(
                betterDate,
                LocalTime.of(hour, minute)
            )
        )

        //Code to resolve edgecase of the event taking longer than midnight
        if ((hour + duration) > 23) {
            eventDuration.add(
                LocalDateTime.of(
                    betterDate.plusDays(1L),
                    LocalTime.of((hour + duration - 23), minute)
                )
            )
        } else {
            eventDuration.add(
                LocalDateTime.of(
                    betterDate,
                    LocalTime.of((hour + duration), minute)
                )
            )
        }
        //creating timeslots with the duration of 1h
        var offset = 1L
        while (eventDuration[1].isAfter(eventDuration[0].plusHours(offset)) || eventDuration[1].isEqual(
                eventDuration[0].plusHours(offset)
            )
        ) {
            for (i in 0 until Random.nextInt(1, 7)) {
                val applicants = mutableListOf<User>()
                for (j in 0 until Random.nextInt(AllSavedUsers.users.size - 1)) {
                    val user = AllSavedUsers.users.values.toList()[j]
                    if (!user.equals(organizer) && !applicants.contains(user))
                        applicants.add(user)
                }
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

    fun addJulyEvent() {
        val dur = mutableListOf<LocalDateTime>()
        val slots = mutableListOf<TimeSlot>()
        dur.add(LocalDateTime.of(2023, 6, 12, 18, 0, 0))
        dur.add(LocalDateTime.of(2023, 6, 12, 22, 0, 0))
        var offset = 1L
        while (dur[1].isAfter(dur[0].plusHours(offset)) || dur[1].isEqual(
                dur[0].plusHours(offset)
            )
        ) {
            slots.add(
                TimeSlot(
                    dur[0].plusHours(offset - 1),
                    dur[0].plusHours(offset),
                    Random.nextDouble(250.0),
                    mutableListOf(),
                    null
                )
            )
            offset++
        }
        events.add(
            Event(
                AllSavedUsers.users["designmaster63"]!!,
                eventImages[0],
                "CoolJulyEvent",
                mutableListOf(),
                "CoolStreet 123",
                "Party Party, yeah!",
                dur[0],
                dur[1],
                LinkedList(slots.toList())
            )
        )
        events.add(
            Event(
                AllSavedUsers.users["theWildDude"]!!,
                eventImages[0],
                "CoolJulyEvent",
                mutableListOf(),
                "CoolStreet 124",
                "Party Party, yeah!",
                dur[0],
                dur[1],
                LinkedList(slots.toList())
            )
        )
    }
}