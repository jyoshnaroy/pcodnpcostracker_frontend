package com.example.pcodpcostracker

import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

data class ChatMessage(
    val text: String,
    val isUser: Boolean
)

class AiChatAdapter(private val messages: MutableList<ChatMessage>) :
    RecyclerView.Adapter<AiChatAdapter.ChatViewHolder>() {

    class ChatViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val messageContainer: LinearLayout = itemView.findViewById(R.id.message_container)
        val messageText: TextView = itemView.findViewById(R.id.message_text)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_chat_message, parent, false)
        return ChatViewHolder(view)
    }

    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) {
        val message = messages[position]
        holder.messageText.text = message.text

        if (message.isUser) {
            // User message - right aligned, pink gradient
            holder.messageContainer.gravity = Gravity.END
            holder.messageText.setBackgroundResource(R.drawable.chat_bubble_user)
            holder.messageText.setTextColor(0xFFFFFFFF.toInt())
        } else {
            // AI message - left aligned, white
            holder.messageContainer.gravity = Gravity.START
            holder.messageText.setBackgroundResource(R.drawable.chat_bubble_ai)
            holder.messageText.setTextColor(0xFF333333.toInt())
        }
    }

    override fun getItemCount(): Int = messages.size

    fun addMessage(message: ChatMessage) {
        messages.add(message)
        notifyItemInserted(messages.size - 1)
    }
}
