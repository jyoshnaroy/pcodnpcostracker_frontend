package com.example.pcodpcostracker

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.*

class LiveChatSupportActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var chatAdapter: ChatAdapter
    private val chatItems = mutableListOf<ChatItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_live_chat_support)

        findViewById<ImageView>(R.id.btn_back).setOnClickListener { finish() }

        recyclerView = findViewById(R.id.recycler_view_chat)
        recyclerView.layoutManager = LinearLayoutManager(this)
        chatAdapter = ChatAdapter(chatItems)
        recyclerView.adapter = chatAdapter

        loadInitialMessages()

        findViewById<ImageView>(R.id.btn_send).setOnClickListener {
            val messageText = findViewById<EditText>(R.id.et_message).text.toString().trim()
            if (messageText.isNotEmpty()) {
                sendMessage(messageText)
                findViewById<EditText>(R.id.et_message).text.clear()
            }
        }
    }

    private fun loadInitialMessages() {
        chatItems.add(ChatItem.MessageReceived("Hello! Welcome to PCOD & PCOS Tracker Support. How can I help you today? ❤️", "10:38 AM"))
        chatItems.add(ChatItem.SupportAgentStatus("Support Agent", "Typically replies in minutes"))
        chatAdapter.notifyDataSetChanged()
    }

    private fun sendMessage(message: String) {
        val currentTime = SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date())
        chatItems.add(ChatItem.MessageSent(message, currentTime))
        chatAdapter.notifyItemInserted(chatItems.size - 1)
        recyclerView.scrollToPosition(chatItems.size - 1)

        // Automated reply after a short delay
        Handler(Looper.getMainLooper()).postDelayed({
            generateAutomatedReply(message)
        }, 1000)
    }

    private fun generateAutomatedReply(userMessage: String) {
        val reply = when {
            userMessage.contains("symptom", ignoreCase = true) -> "You can track your symptoms from the Dashboard. Just tap on 'Track Symptoms' and follow the questionnaire."
            userMessage.contains("period", ignoreCase = true) || userMessage.contains("cycle", ignoreCase = true) -> "To log your period, go to 'Cycle Tracker' from the Dashboard and tap on 'Log Period'."
            userMessage.contains("diet", ignoreCase = true) || userMessage.contains("nutrition", ignoreCase = true) -> "The 'Diet & Nutrition' section in the app provides personalized meal plans and nutritional guidance."
            userMessage.contains("report", ignoreCase = true) -> "You can export your health reports in PDF format from the 'Medical Reports' section."
            userMessage.contains("doctor", ignoreCase = true) || userMessage.contains("appointment", ignoreCase = true) -> "While you can't book appointments directly, you can share your health reports with your doctor."
            userMessage.contains("password", ignoreCase = true) -> "You can reset your password by using the 'Forgot Password' option on the login screen."
            else -> "I'm sorry, I don't have information about that. For further assistance, please wait for a support agent."
        }

        addBotMessage(reply)
    }

    private fun addBotMessage(message: String) {
        val currentTime = SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date())
        chatItems.add(ChatItem.MessageReceived(message, currentTime))
        chatAdapter.notifyItemInserted(chatItems.size - 1)
        recyclerView.scrollToPosition(chatItems.size - 1)
    }

    sealed class ChatItem {
        data class MessageReceived(val message: String, val time: String) : ChatItem()
        data class MessageSent(val message: String, val time: String) : ChatItem()
        data class SupportAgentStatus(val agentName: String, val status: String) : ChatItem()
    }

    class ChatAdapter(private val items: List<ChatItem>) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

        companion object {
            private const val TYPE_MESSAGE_RECEIVED = 0
            private const val TYPE_MESSAGE_SENT = 1
            private const val TYPE_SUPPORT_AGENT_STATUS = 2
        }

        override fun getItemViewType(position: Int): Int {
            return when (items[position]) {
                is ChatItem.MessageReceived -> TYPE_MESSAGE_RECEIVED
                is ChatItem.MessageSent -> TYPE_MESSAGE_SENT
                is ChatItem.SupportAgentStatus -> TYPE_SUPPORT_AGENT_STATUS
            }
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
            val inflater = LayoutInflater.from(parent.context)
            return when (viewType) {
                TYPE_MESSAGE_RECEIVED -> {
                    val view = inflater.inflate(R.layout.item_chat_message_received, parent, false)
                    MessageReceivedViewHolder(view)
                }
                TYPE_MESSAGE_SENT -> {
                    val view = inflater.inflate(R.layout.item_chat_message_sent, parent, false)
                    MessageSentViewHolder(view)
                }
                else -> {
                    val view = inflater.inflate(R.layout.item_support_agent_status, parent, false)
                    SupportAgentStatusViewHolder(view)
                }
            }
        }

        override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
            when (val item = items[position]) {
                is ChatItem.MessageReceived -> (holder as MessageReceivedViewHolder).bind(item)
                is ChatItem.MessageSent -> (holder as MessageSentViewHolder).bind(item)
                is ChatItem.SupportAgentStatus -> (holder as SupportAgentStatusViewHolder).bind(item)
            }
        }

        override fun getItemCount(): Int = items.size

        class MessageReceivedViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            fun bind(item: ChatItem.MessageReceived) {
                itemView.findViewById<TextView>(R.id.text_message_body).text = item.message
                itemView.findViewById<TextView>(R.id.text_message_time).text = item.time
            }
        }

        class MessageSentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            fun bind(item: ChatItem.MessageSent) {
                itemView.findViewById<TextView>(R.id.text_message_body).text = item.message
                itemView.findViewById<TextView>(R.id.text_message_time).text = item.time
            }
        }

        class SupportAgentStatusViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            fun bind(item: ChatItem.SupportAgentStatus) {
                // Nothing to bind for now as the layout is static
            }
        }
    }
}
