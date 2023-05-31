package at.ac.univie.hci.ProjectM3.model.initializer

/**
 * @author Florian Hejze
 * */
import android.content.Context
import at.ac.univie.hci.ProjectM3.model.artist.AllArtists
import at.ac.univie.hci.ProjectM3.model.chat.AllChats
import at.ac.univie.hci.ProjectM3.model.chat.Chat
import at.ac.univie.hci.ProjectM3.model.chat.chatters.Chatter
import at.ac.univie.hci.ProjectM3.model.chat.messages.Message
import at.ac.univie.hci.ProjectM3.model.event.AllEvents
import at.ac.univie.hci.ProjectM3.model.event.Event
import at.ac.univie.hci.ProjectM3.model.event.timeslot.TimeSlot
import at.ac.univie.hci.ProjectM3.model.user.AllSavedUsers
import at.ac.univie.hci.ProjectM3.model.user.UserData
import java.time.LocalDateTime
import java.time.Month
import java.util.LinkedList

object DataInitializer {
    //orchestrates the initialistion of all data objects
    @Synchronized
    fun initializeData(context: Context) {
        if (UserData.initDone)
            return
        AllArtists.initialize(context)
        AllSavedUsers.initialize()
        AllEvents.initialize(context)
        AllChats.initialize()

        mockupDataTask2()

        UserData.initDone = true

        println("All Data has been initialized!")
    }

    fun mockupDataTask2() {
        val owner = AllSavedUsers.users["theWildDude"] !!
        val timeSlots = LinkedList<TimeSlot>()
        timeSlots.add(
            TimeSlot(
                LocalDateTime.of(2023, Month.JULY, 5, 22, 0, 0),
                LocalDateTime.of(2023, Month.JULY, 5, 20, 0, 0),
                100.0,
                mutableListOf(AllSavedUsers.users["designmaster63"] !!, AllSavedUsers.users["flawlessstudent8"] !!),
                null
            )
        )
        timeSlots.add(
            TimeSlot(
                LocalDateTime.of(2023, Month.JULY, 5, 20, 0, 0),
                LocalDateTime.of(2023, Month.JULY, 6, 2, 0, 0),
                100.0,
                mutableListOf(AllSavedUsers.users["icestone02"] !!, AllSavedUsers.users["flawlessstudent8"] !!),
                null
            )
        )
        val event = Event(
            owner,
            null,
            "Techno Utz Utz",
            listOf("Techno"),
            "Bruneck, Schlossberg",
            "Kommm und zelebrier mit uns ein hedonistisches Freudenspetakel auf unseren Festival \"Techno Utz Utz\". Zu den Beat von Lily Palme, I hate Mopeds, Boris Brechreiz, 88888888, Kunstklinger und vielen mehr.\nWir bräuchten noch 2 Artists für die Newcomer Stage",
            LocalDateTime.of(2023, Month.JULY, 4, 20, 0, 0),
            LocalDateTime.of(2023, Month.JULY, 7, 12, 0, 0),
            timeSlots
        )
        AllEvents.events.add(event)
        val chatter = AllSavedUsers.users["icestone02"] !!
        val chat = Chat(
            mutableListOf(Chatter(chatter, 0), Chatter(owner, 1)),
            event
        )
        val message = Message(LocalDateTime.now(), "Hey, I would reaaaallyy like to play on your festival. Please, please, please. I am also very professional.", chatter)
        chat.chatlog.add(message)
        AllChats.chats.add(chat)
    }
}