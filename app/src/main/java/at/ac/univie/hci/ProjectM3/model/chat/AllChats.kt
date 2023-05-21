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
        for (event in AllEvents.events)
            createChatWithContent(event)
        println("Chats done!")
    }

    fun createChatWithContent(event: Event) {

        val artists = mutableListOf<Artist>()
        for (timeSlot in event.timeSlots) {
            for (applicant in timeSlot.applicants)
                if (!artists.contains(applicant)) {
                    artists.add(applicant)
                }
            for (artist in AllSavedUsers.users.values.filter { user -> artists.contains(user.artistProfile) }) {
                val chatters = mutableListOf<Chatter>()
                chatters.add(Chatter(artist))
                chatters.add(Chatter(event.organizer))
                val messages = mutableListOf<Message>()
                var lastMessage = generatePastDate(null)
                for (i in 0 until Random.nextInt(10)) {
                    lastMessage = generatePastDate(lastMessage)
                    messages.add(
                        Message(
                            lastMessage, fakeGenerator.lorem().paragraph(
                                Random.nextInt(5)
                            ), if (Random.nextBoolean()) artist else event.organizer
                        )
                    )
                }
                chats.add(Chat(chatters, event, messages))
            }
        }
    }

    fun createEmptyChat(artist: User, event: Event): Chat {
        val participants = mutableListOf<Chatter>()
        participants.add(Chatter(artist))
        participants.add(Chatter(event.organizer))
        val chat = Chat(participants, event, mutableListOf())
        chats.add(chat)
        return chat
    }

    fun generatePastDate(last: LocalDateTime?): LocalDateTime {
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