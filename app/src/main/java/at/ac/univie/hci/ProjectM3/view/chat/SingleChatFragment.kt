package at.ac.univie.hci.ProjectM3.view.chat

/**
 * @author Florian Hejze
 * */
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.MultiAutoCompleteTextView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.chat.AllChats
import at.ac.univie.hci.ProjectM3.model.chat.Chat
import at.ac.univie.hci.ProjectM3.model.chat.messages.Message
import at.ac.univie.hci.ProjectM3.model.user.UserData
import at.ac.univie.hci.ProjectM3.view.chat.messages.MessagesAdapter
import java.time.LocalDateTime

class SingleChatFragment() : Fragment() {
    val args: SingleChatFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        super.onCreate(savedInstanceState)
        //find correct chat
        val chat: Chat = AllChats.chats.find { it.id == args.chatId }!!
        //set unread messages to 0
        chat.participants.find { chatter -> chatter.user.equals(UserData.user) }!!.unreadMessages =
            0
        lateinit var view: View
        //If the user is the Artist inflate the Artist Chat layout, otherwise the organizer Chat layout
        if (UserData.isArtist)
            view = inflater.inflate(R.layout.single_chat_fragment, container, false)
        else
            view = inflater.inflate(R.layout.organizer_single_chat_fragment, container, false)

        val backButton = view.findViewById<ImageButton>(R.id.BackButton)
        val eventProfilePicture = view.findViewById<ImageView>(R.id.EventProfilePicture)
        val eventName = view.findViewById<TextView>(R.id.ChatEventName)
        //Set Artist Name if looking at Chat as Organizer
        if (!UserData.isArtist) {
            val artistName = view.findViewById<TextView>(R.id.ChatArtistName)
            val artist = chat.participants.find { participant ->
                !participant.user.equals(UserData.user)
            }!!
            artistName.text = artist.user.artistProfile.name
        }
        val messagesRecycler = view.findViewById<RecyclerView>(R.id.MessagesRecycler)
        val messageEntryField = view.findViewById<MultiAutoCompleteTextView>(R.id.MessageEntryField)
        val sendButton = view.findViewById<ImageButton>(R.id.SendButton)

        eventProfilePicture.setImageBitmap(chat.event.image)

        eventName.text = chat.event.name

        messagesRecycler.layoutManager = LinearLayoutManager(view.context)
        messagesRecycler.adapter = MessagesAdapter(chat.chatlog)

        backButton.setOnClickListener {
            requireActivity().supportFragmentManager.popBackStack()
        }
        //add message to chatlog after clicking on send button
        sendButton.setOnClickListener {

            val message =
                Message(LocalDateTime.now(), messageEntryField.text.toString(), UserData.user)
            chat.chatlog.add(message)
            messagesRecycler.adapter = MessagesAdapter(chat.chatlog)
            messageEntryField.text.clear()
            messageEntryField.clearFocus()
            for (participant in chat.participants.filter { chatter -> !chatter.user.equals(UserData.user) }) {
                participant.unreadMessages += 1
            }
        }

        return view
    }
}