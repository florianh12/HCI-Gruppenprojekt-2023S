package at.ac.univie.hci.ProjectM3.view.filters

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R

/**
 * @author David Wild
 * Used for displaying the genres as Textboxes, so the user can select them
 */
class GenreAdapter : RecyclerView.Adapter<GenreAdapter.ViewHolder>() {
    private var disableItems = false

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val checkBoxGenre: CheckBox

        init {
            checkBoxGenre = view.findViewById(R.id.checkBoxGenre)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.checkbox_genre, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return FilterArgs.genreTags.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val genre = FilterArgs.FilterConsts.GENRES[position]

        holder.checkBoxGenre.text = genre
        holder.checkBoxGenre.isChecked = FilterArgs.genreTags[genre] !!
        holder.checkBoxGenre.setOnCheckedChangeListener() { _, checked ->
            FilterArgs.genreTags[genre] = checked
        }
        holder.checkBoxGenre.isEnabled = !disableItems
    }

    @SuppressLint("NotifyDataSetChanged")
    fun setDisableItems(disabled: Boolean) {
        disableItems = disabled
        notifyDataSetChanged()
    }
}