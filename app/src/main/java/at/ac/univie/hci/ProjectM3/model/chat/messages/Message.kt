package at.ac.univie.hci.ProjectM3.model.chat.messages

import at.ac.univie.hci.ProjectM3.model.user.User
import java.time.LocalDateTime

data class Message(
    val timestamp: LocalDateTime = LocalDateTime.now(),
    val content: String = "Message",
    val from: User
)
