package at.ac.univie.hci.ProjectM3.view.chat.messages

/**
 * @author Florian Hejze
 * */
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import at.ac.univie.hci.ProjectM3.R
import at.ac.univie.hci.ProjectM3.model.chat.messages.Message
import at.ac.univie.hci.ProjectM3.model.user.UserData
import java.time.format.DateTimeFormatter

class MessagesAdapter(val chatLog: MutableList<Message>) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    val my = 1
    val received = 2

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        //switch between viewholder creation method based on viewType, based on getItemViewType function
        if (viewType == my) {
            return MyMessageViewHolder(
                LayoutInflater.from(parent.context).inflate(R.layout.my_message, parent, false)
            )
        } else {
            return ReceivedMessageViewHolder(
                LayoutInflater.from(parent.context)
                    .inflate(R.layout.received_message, parent, false)
            )
        }
    }

    //function switches between id for viewholder type based on who sent the message
    override fun getItemViewType(position: Int): Int {
        val currentMessage = chatLog[position]

        if (currentMessage.from.equals(UserData.user))
            return my

        return received
    }

    override fun getItemCount(): Int {
        return chatLog.size
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        //implements different bind strategy based on viewholder type
        if (holder.javaClass == MyMessageViewHolder::class.java) {
            val viewHolder = holder as MyMessageViewHolder
            viewHolder.messageText.text = chatLog[position].content
            viewHolder.timeStamp.text =
                chatLog[position].timestamp.format(DateTimeFormatter.ofPattern("HH:mm  dd. MMMM yyyy"))
        } else {
            val viewHolder = holder as ReceivedMessageViewHolder
            viewHolder.messageText.text = chatLog[position].content
            viewHolder.timeStamp.text =
                chatLog[position].timestamp.format(DateTimeFormatter.ofPattern("HH:mm dd.MM.yyyy"))
        }
    }

    inner class MyMessageViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val messageText = view.findViewById<TextView>(R.id.MyMessage)
        val timeStamp = view.findViewById<TextView>(R.id.TimeStamp)
    }

    inner class ReceivedMessageViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val messageText = view.findViewById<TextView>(R.id.ReceivedMessage)
        val timeStamp = view.findViewById<TextView>(R.id.TimeStamp)
    }
}