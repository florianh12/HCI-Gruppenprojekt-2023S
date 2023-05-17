package at.ac.univie.hci.ProjectM3.view.event.genretags

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R

class GenreTagAdapter(val genreTags : List<String>) : RecyclerView.Adapter<GenreTagAdapter.TagsViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TagsViewHolder {
        return TagsViewHolder(LayoutInflater.from(parent?.context).inflate(R.layout.genre_tag_recycler_row,parent,false))
    }

    override fun onBindViewHolder(holder: TagsViewHolder, position: Int) {
        holder.tagName.text = genreTags[position]
    }

    override fun getItemCount(): Int {
        return genreTags.size
    }
    inner class TagsViewHolder(tagsView: View) : RecyclerView.ViewHolder(tagsView) {
        val tagName = tagsView.findViewById<TextView>(R.id.Tag)
    }
}