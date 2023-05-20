package at.ac.univie.hci.ProjectM3.model.event

import java.time.LocalDate

object UserDateEventHolder {
    val events = HashMap<String, HashMap<LocalDate, List<Event>>>()
}
