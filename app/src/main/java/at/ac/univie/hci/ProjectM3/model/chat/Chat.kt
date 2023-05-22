package at.ac.univie.hci.ProjectM3.model.chat

/**
 * @author Florian Hejze, David Wild
 * */
import at.ac.univie.hci.ProjectM3.model.chat.chatters.Chatter
import at.ac.univie.hci.ProjectM3.model.chat.messages.Message
import at.ac.univie.hci.ProjectM3.model.event.Event

//Consists of a participant list and a list of messages that can be associated with one of the participants
data class Chat(
    val participants: MutableList<Chatter> = mutableListOf(),
    val event: Event,
    val chatlog: MutableList<Message> = mutableListOf()
) {
    val id: Int = counter++

    companion object {
        var counter = 0
    }

}