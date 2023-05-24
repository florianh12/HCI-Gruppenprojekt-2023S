package at.ac.univie.hci.ProjectM3.view.chat

/**
 * @author Florian Hejze
 */
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.chat.AllChats
import at.ac.univie.hci.ProjectM3.model.chat.Chat
import at.ac.univie.hci.ProjectM3.model.user.UserData

//initialize Recyclerview with corresponding data
class ChatFragment() : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        //filter chats for current user, who is not organizer of the event if looking as artist
        //if looking as Organizer look for current User who is the event organizer
        lateinit var chats: MutableList<Chat>
        if (UserData.isArtist)
            chats =
                AllChats.chats.filter { chat -> chat.participants.any { it.user == UserData.user } && chat.event.organizer != UserData.user } as MutableList<Chat>
        else
            chats =
                AllChats.chats.filter { chat -> chat.participants.any { it.user == UserData.user } && chat.event.organizer == UserData.user } as MutableList<Chat>

        val view = inflater.inflate(R.layout.chat_view, container, false)
        val chatRecycler = view.findViewById<RecyclerView>(R.id.ChatRecycler)
        chatRecycler.layoutManager = LinearLayoutManager(view.context)
        chatRecycler.adapter = ChatAdapter(chats)

        return view
    }
}