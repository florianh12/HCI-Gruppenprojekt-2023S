package at.ac.univie.hci.ProjectM3.model.eventorganizer

import android.content.Context
import at.ac.univie.hci.ProjectM3.model.artist.AllArtists

object AllEventOrganizers {
    val organizers = mutableListOf<EventOrganizer>()

    fun initialize(context: Context) {
        AllArtists.initialize(context)
        for (artist in AllArtists.artists)
            EventOrganizer(mutableListOf())

    }
}