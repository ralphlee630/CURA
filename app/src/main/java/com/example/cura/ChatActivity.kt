package com.example.cura

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ChatActivity : AppCompatActivity() {

    private lateinit var recyclerChat: RecyclerView
    private lateinit var etMessage: EditText
    private lateinit var btnSend: ImageButton

    // use one list type: MutableList<ChatMessage>
    private val messages = mutableListOf<ChatMessage>()
    private lateinit var adapter: ChatAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat)

        recyclerChat = findViewById(R.id.recyclerChat)
        etMessage = findViewById(R.id.etMessage)     // <- make sure this ID matches your XML
        btnSend = findViewById(R.id.btnSend)

        adapter = ChatAdapter(messages)
        recyclerChat.layoutManager = LinearLayoutManager(this)
        recyclerChat.adapter = adapter

        // optional starter message
        messages.add(ChatMessage("Hello! How can I assist you today?", isBot = true))
        adapter.notifyItemInserted(messages.size - 1)

        btnSend.setOnClickListener {
            val userText = etMessage.text.toString().trim()
            if (userText.isNotEmpty()) {
                addMessage(ChatMessage(userText, isBot = false))
                etMessage.text.clear()
                respond(userText)
            }
        }
    }

    private fun addMessage(msg: ChatMessage) {
        messages.add(msg)
        adapter.notifyItemInserted(messages.size - 1)
        recyclerChat.scrollToPosition(messages.size - 1)
    }

    private fun respond(input: String) {
        val reply = when {
            input.contains("fever", true) -> "It sounds like you have a fever. Monitor temperature and rest."
            input.contains("headache", true) -> "Try staying hydrated and resting. Any other symptoms?"
            input.contains("help", true) -> "Tell me your main symptom and how long you've had it."
            input.contains("yes", true) -> "Would you like health tips or to find nearby clinics?"
            else -> "I understand. Would you like some health tips or to call emergency services?"
        }
        addMessage(ChatMessage(reply, isBot = true))
    }
}
