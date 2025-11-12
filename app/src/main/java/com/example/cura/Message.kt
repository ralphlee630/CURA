package com.example.cura

data class Message(
    val text: String,
    val isUser: Boolean // true = user message, false = bot message
)
