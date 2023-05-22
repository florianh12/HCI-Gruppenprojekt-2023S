package at.ac.univie.hci.ProjectM3.view.chat

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.navigation.findNavController
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.chat.Chat
import at.ac.univie.hci.ProjectM3.model.user.UserData

class ChatAdapter(private val myChats: MutableList<Chat>) :
    RecyclerView.Adapter<ChatAdapter.ChatViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        return ChatViewHolder(
            LayoutInflater.from(parent.context).inflate(R.layout.chat_card_view, parent, false)
        )

    }

    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) {
        holder.eventProfilePicture.setImageBitmap(myChats[position].event.image)
        holder.eventName.text = myChats[position].event.name
        val unread = myChats[position].participants.find { paricipant ->
            paricipant.user.username.equals(UserData.user.username)
        }?.unreadMessages
        if (unread!! > 0)
            holder.unreadMessages.text = (unread as? String)
        else {
            holder.unreadMessages.visibility = View.INVISIBLE
        }
        holder.itemView.setOnClickListener { v: View ->
            val action = ChatFragmentDirections.actionChatFragment(myChats[position].id)
            v.findNavController().navigate(action)
        }
    }

    override fun getItemCount(): Int {
        return myChats.size
    }

    inner class ChatViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val eventProfilePicture = view.findViewById<ImageView>(R.id.EventProfilePicture)
        val eventName = view.findViewById<TextView>(R.id.EventName)
        val unreadMessages = view.findViewById<TextView>(R.id.UnreadMessages)
    }
}