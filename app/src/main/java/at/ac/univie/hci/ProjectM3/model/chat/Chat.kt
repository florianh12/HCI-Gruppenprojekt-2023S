package at.ac.univie.hci.ProjectM3.model.chat

import at.ac.univie.hci.ProjectM3.model.chat.messages.Message
import at.ac.univie.hci.ProjectM3.model.event.Event
import at.ac.univie.hci.ProjectM3.model.user.User

data class Chat (val artist: User, val organizer: User, val event: Event, val chatlog: MutableMap<Message, User>)