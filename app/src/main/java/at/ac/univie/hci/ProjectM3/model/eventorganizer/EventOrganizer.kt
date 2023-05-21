package at.ac.univie.hci.ProjectM3.model.eventorganizer

import at.ac.univie.hci.ProjectM3.model.event.Event


data class EventOrganizer(val myEvents: MutableList<Event> = mutableListOf())