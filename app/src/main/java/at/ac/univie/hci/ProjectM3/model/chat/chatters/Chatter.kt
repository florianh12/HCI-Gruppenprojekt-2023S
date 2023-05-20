package at.ac.univie.hci.ProjectM3.model.chat.chatters

import at.ac.univie.hci.ProjectM3.model.user.User

data class Chatter(val user: User = User(), var unreadMessages: Int = 0)