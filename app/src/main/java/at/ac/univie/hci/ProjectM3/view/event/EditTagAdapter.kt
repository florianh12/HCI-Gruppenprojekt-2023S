package at.ac.univie.hci.ProjectM3.view.event

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.event.TagList

class EditTagAdapter : RecyclerView.Adapter<EditTagViewHolder>(){
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EditTagViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val tag_row = layoutInflater.inflate(R.layout.tags_edit_event_cv, parent, false)
        return EditTagViewHolder(tag_row)
    }

    //getting item count
    override fun getItemCount(): Int {
        return TagList.tags.size
    }

    //initialising each object of the holder
    override fun onBindViewHolder(holder: EditTagViewHolder, position: Int) {
        val view = holder.itemView
        val tagText = view.findViewById<TextView>(R.id.tagTextEdit)
        val deleteButton = view.findViewById<ImageButton>(R.id.EditTagDeleteButton)

        tagText.text = TagList.tags[position]

        //setting listener to be able to delete tags as well
        deleteButton.setOnClickListener {
            TagList.tags.removeAt(position)
            notifyItemRemoved(position)
            notifyItemRangeChanged(position, TagList.tags.size)
        }
    }

}

class EditTagViewHolder(v: View) : RecyclerView.ViewHolder(v){}