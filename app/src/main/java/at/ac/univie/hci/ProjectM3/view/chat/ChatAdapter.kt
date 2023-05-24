package at.ac.univie.hci.ProjectM3.view.chat

/**
 * @author Florian Hejze
 */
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

//Show all open Chats in the recyclerview as cardview
class ChatAdapter(private val myChats: MutableList<Chat>) :
    RecyclerView.Adapter<ChatAdapter.ChatViewHolder>() {


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        //Select correct Layout for Chat, depnding on viewing asd Artist or Organizer
        if (UserData.isArtist)
            return ChatViewHolder(
                LayoutInflater.from(parent.context).inflate(R.layout.chat_card_view, parent, false)
            )
        return ChatViewHolder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.organizer_chat_card_view, parent, false)
        )
    }

    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) {
        holder.eventProfilePicture.setImageBitmap(myChats[position].event.image)
        holder.eventName.text = myChats[position].event.name

        //Set Artist Name if looking as organizer
        if (!UserData.isArtist) {
            val artist = myChats[position].participants.find { participant ->
                !participant.user.equals(UserData.user)
            }!!
            holder.itemView.findViewById<TextView>(R.id.ArtistName).text =
                artist.user.artistProfile.name
        }


        val unread = myChats[position].participants.find { participant ->
            participant.user.equals(UserData.user)
        }!!.unreadMessages
        //Show unread message count if there are any otherwise hide textview
        if (unread > 0)
            holder.unreadMessages.text = String() + unread
        else {
            holder.unreadMessages.visibility = View.INVISIBLE
        }
        //Move to chat on click of cardview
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