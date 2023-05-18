package at.ac.univie.hci.ProjectM3.model.eventorganizer

import at.ac.univie.hci.ProjectM3.model.event.Event
import at.ac.univie.hci.ProjectM3.model.user.User


data class EventOrganizer(var name: String, val myEvents: MutableList<Event>)