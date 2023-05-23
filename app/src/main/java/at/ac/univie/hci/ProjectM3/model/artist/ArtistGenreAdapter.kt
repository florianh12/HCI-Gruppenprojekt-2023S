package at.ac.univie.hci.ProjectM3.model.artist

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R

/**
 * Adapter for the recycler view to select the genres in the artist profile
 * @author Steininger Philipp
 * @param genres Map of all genres with information, if they should be selected
 */
class ArtistGenreAdapter(genres: LinkedHashMap<String, Boolean>) :
    RecyclerView.Adapter<ArtistGenreAdapter.ViewHolder>() {
    val artistGenres: LinkedHashMap<String, Boolean> = genres

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val checkBoxGenre: CheckBox

        init {
            checkBoxGenre = view.findViewById(R.id.checkBoxGenre)
        }
    }

    /**
     * Create the view holder for the element
     */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.checkbox_genre, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return artistGenres.size
    }

    /**
     * Bind the element data to the view by using the holder
     */
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val genre = ArrayList(artistGenres.keys)[position]
        holder.checkBoxGenre.isChecked = artistGenres[genre]!!
        holder.checkBoxGenre.text = genre
        holder.checkBoxGenre.setOnCheckedChangeListener() { _, checked ->
            artistGenres[genre] = checked
        }
    }
}