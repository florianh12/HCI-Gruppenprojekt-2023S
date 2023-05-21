package at.ac.univie.hci.ProjectM3.model.chat

import at.ac.univie.hci.ProjectM3.model.artist.Artist
import at.ac.univie.hci.ProjectM3.model.chat.chatters.Chatter
import at.ac.univie.hci.ProjectM3.model.chat.messages.Message
import at.ac.univie.hci.ProjectM3.model.event.AllEvents
import at.ac.univie.hci.ProjectM3.model.event.Event
import at.ac.univie.hci.ProjectM3.model.user.AllSavedUsers
import at.ac.univie.hci.ProjectM3.model.user.User
import com.github.javafaker.Faker
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.util.concurrent.TimeUnit
import kotlin.random.Random
import kotlin.time.Duration.Companion.days
import kotlin.time.DurationUnit

object AllChats {
    val chats = mutableListOf<Chat>()
    val fakeGenerator = Faker()

    fun initialize() {
        //creates non-empty example chats with lorem ipsum like text
        for (event in AllEvents.events)
            createChatWithContent(event)
        println("Chats done!")
    }

    fun createChatWithContent(event: Event) {
        // find all artists participating in the event without duplicates
        val artists = mutableListOf<Artist>()
        for (timeSlot in event.timeSlots) {
            for (applicant in timeSlot.applicants)
                if (!artists.contains(applicant)) {
                    artists.add(applicant)
                }
            //find the corresponding User profiles and create chats between them and the organizer
            for (artist in AllSavedUsers.users.values.filter { user -> artists.contains(user.artistProfile) }) {
                //generate chatter list
                val chatters = mutableListOf<Chatter>()
                chatters.add(Chatter(artist))
                chatters.add(Chatter(event.organizer))
                //generate message log
                val messages = mutableListOf<Message>()
                var lastMessage = generateMessageDate(null)
                for (i in 0 until Random.nextInt(10)) {
                    lastMessage = generateMessageDate(lastMessage)
                    val from = if (Random.nextBoolean()) artist else event.organizer
                    messages.add(
                        Message(
                            lastMessage, fakeGenerator.lorem().paragraph(
                                Random.nextInt(5)
                            ), from
                        )
                    )
                    // Increase unread messages for the chatter that didn't write it
                    for (chatter in chatters)
                        if (!chatter.user.username.equals(from.username))
                            chatter.unreadMessages++

                }
                chats.add(Chat(chatters, event, messages))
            }
        }
    }

    //utility function, that is supposed to help create a new chat
    fun createEmptyChat(artist: User, event: Event): Chat {
        val participants = mutableListOf<Chatter>()
        participants.add(Chatter(artist))
        participants.add(Chatter(event.organizer))
        val chat = Chat(participants, event, mutableListOf())
        chats.add(chat)
        return chat
    }

    fun generateMessageDate(last: LocalDateTime?): LocalDateTime {
        //create date, that is more recent than the last
        if (last == null) {
            val date = fakeGenerator.date().past(365, TimeUnit.DAYS)
            val hour = Random.nextInt(24)
            val minute = (Random.nextInt(60))
            return LocalDateTime.of(
                LocalDate.of(date.year, (date.month + 1), date.date.days.toInt(DurationUnit.DAYS)),
                LocalTime.of(hour, minute)
            )
        } else {
            return last.plusHours(Random.nextLong(48)).plusMinutes(Random.nextLong(60))
        }
    }
}