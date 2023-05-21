package at.ac.univie.hci.ProjectM3.model.chat

import at.ac.univie.hci.ProjectM3.model.artist.Artist
import at.ac.univie.hci.ProjectM3.model.chat.chatters.Chatter
import at.ac.univie.hci.ProjectM3.model.chat.messages.Message
import at.ac.univie.hci.ProjectM3.model.event.Event
import at.ac.univie.hci.ProjectM3.model.user.AllSavedUsers
import at.ac.univie.hci.ProjectM3.model.user.User
import com.github.javafaker.Faker
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.util.concurrent.TimeUnit
import kotlin.random.Random

object AllChats {
    val chats = mutableListOf<Chat>()
    val fakeGenerator = Faker()

    fun createChatWithContent(event: Event) {
        val artists = mutableListOf<Artist>()
        for (timeSlot in event.timeSlots) {
            for (applicant in timeSlot.applicants)
                if (!artists.contains(applicant)) {
                    artists.add(applicant)
                }
            val organizer =
                AllSavedUsers.users.values.find { user -> user.eventOrganizerProfile.equals(event.organizer) } as User
            for (artist in AllSavedUsers.users.values.filter { user -> artists.contains(user.artistProfile) }) {
                val chatters = mutableListOf<Chatter>()
                chatters.add(Chatter(artist))
                chatters.add(Chatter(organizer))
                val messages = mutableListOf<Message>()
                var lastMessage = generatePastDate(null)
                for (i in 0 until Random.nextInt(10)) {
                    lastMessage = generatePastDate(lastMessage)
                    messages.add(
                        Message(
                            lastMessage, fakeGenerator.lorem().paragraph(
                                Random.nextInt(5)
                            ), if (Random.nextBoolean()) artist else organizer
                        )
                    )
                }
                chats.add(Chat(chatters, event, messages))
            }
        }
    }

    fun createEmptyChat(artist: User, event: Event): Chat {
        val participants = mutableListOf<Chatter>()
        val artistUser =
            AllSavedUsers.users.values.find { participant -> artist.equals(participant.artistProfile) } as User
        val organizer =
            AllSavedUsers.users.values.find { participant ->
                participant.eventOrganizerProfile.equals(
                    event.organizer
                )
            } as User
        participants.add(Chatter(artistUser))
        participants.add(Chatter(organizer))
        val chat = Chat(participants, event, mutableListOf())
        chats.add(chat)
        return chat
    }

    fun generatePastDate(last: LocalDateTime?): LocalDateTime {
        do {
            val date = fakeGenerator.date().past(365, TimeUnit.DAYS)
            val hour = Random.nextInt(24)
            val minute = (Random.nextInt(60))
            val newDate = LocalDateTime.of(
                LocalDate.of(date.year, date.month, date.day),
                LocalTime.of(hour, minute)
            )
            if (last == null || last.isBefore(newDate))
                return newDate
        } while (true)

    }
}