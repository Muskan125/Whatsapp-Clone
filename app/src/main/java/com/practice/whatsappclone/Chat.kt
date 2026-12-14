package com.practice.whatsappclone.data

data class Chat(
    val id: Int,
    val name: String,
    val lastMessage: String,
    val timestamp: String,
    val unreadCount: Int,
    val isOnline: Boolean,
    val isMuted: Boolean
)
