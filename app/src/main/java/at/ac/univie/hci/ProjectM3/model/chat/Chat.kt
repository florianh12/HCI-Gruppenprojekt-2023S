package at.ac.univie.hci.ProjectM3.model.chat

import at.ac.univie.hci.ProjectM3.model.chat.chatters.Chatter
import at.ac.univie.hci.ProjectM3.model.chat.messages.Message
import at.ac.univie.hci.ProjectM3.model.event.Event
import at.ac.univie.hci.ProjectM3.model.user.User
import java.time.LocalDateTime

data class Chat(
    val participants: MutableList<Chatter> = mutableListOf(),
    val event: Event = Event(),
    val chatlog: MutableList<Message> = mutableListOf()
) {
    init {
        participants.add(Chatter(User("Test")))
        participants.add(Chatter())
        chatlog.add(Message(LocalDateTime.now(), "Message1", participants[0].user))
        chatlog.add(Message(LocalDateTime.now(), "Message2", participants[1].user))
    }
}