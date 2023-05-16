package at.ac.univie.hci.ProjectM3.view.artist

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import androidx.cardview.widget.CardView
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.artist.Artist

class ArtistView(context:Context, attrs:AttributeSet, artist:Artist) : CardView(context, attrs) {
    init {
        LayoutInflater.from(context).inflate(R.layout.artist_card_view, this, true)


    }
}