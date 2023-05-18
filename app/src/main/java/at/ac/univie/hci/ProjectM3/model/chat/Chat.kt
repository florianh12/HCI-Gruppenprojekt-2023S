package at.ac.univie.hci.ProjectM3.model.chat

import at.ac.univie.hci.ProjectM3.model.chat.chatters.Chatter
import at.ac.univie.hci.ProjectM3.model.chat.messages.Message
import at.ac.univie.hci.ProjectM3.model.event.Event

data class Chat (val participants: MutableList<Chatter>, val event: Event, val chatlog: MutableList<Message>)