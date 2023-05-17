package at.ac.univie.hci.ProjectM3.view.event.images

import android.graphics.Bitmap
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R

class EventImagePageAdapter(val images : List<Bitmap>) : RecyclerView.Adapter<EventImagePageAdapter.EventImagePageViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EventImagePageAdapter.EventImagePageViewHolder {
        return EventImagePageViewHolder(LayoutInflater.from(parent?.context).inflate(R.layout.event_images_viewpager_page,parent,false))
    }

    override fun onBindViewHolder(holder: EventImagePageAdapter.EventImagePageViewHolder, position: Int
    ) {
        holder.imageView.setImageBitmap(images[position])
    }

    override fun getItemCount(): Int {
        return images.size
    }


    inner class EventImagePageViewHolder(view : View) : RecyclerView.ViewHolder(view) {
        val imageView = view.findViewById<ImageView>(R.id.EventImage)
    }

}