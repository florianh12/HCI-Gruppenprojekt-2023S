package at.ac.univie.hci.ProjectM3.model.chat.chatters

import at.ac.univie.hci.ProjectM3.model.user.User

//also stores the amount of unread messages
data class Chatter(val user: User = User(), var unreadMessages: Int = 0)