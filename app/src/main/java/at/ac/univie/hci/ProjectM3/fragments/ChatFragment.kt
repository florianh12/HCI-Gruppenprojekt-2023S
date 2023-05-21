package at.ac.univie.hci.ProjectM3.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.chat.Chat
import at.ac.univie.hci.ProjectM3.view.chat.ChatAdapter

class ChatFragment(val myChats: MutableList<Chat>) : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.chat_view, container, false)
        val chatRecycler = view.findViewById<RecyclerView>(R.id.ChatRecycler)
        chatRecycler.layoutManager = LinearLayoutManager(view.context)
        chatRecycler.adapter = ChatAdapter(myChats)

        return view
    }
}