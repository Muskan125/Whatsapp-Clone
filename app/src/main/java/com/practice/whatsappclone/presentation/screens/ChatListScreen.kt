package com.practice.whatsappclone.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.practice.whatsappclone.Chat
import com.practice.whatsappclone.presentation.ChatRepository
import com.practice.whatsappclone.presentation.components.ChatCard
import com.practice.whatsappclone.presentation.components.SearchBar
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun ChatListScreen() {
    val context = LocalContext.current

    var chatList by remember {
        mutableStateOf<List<Chat>>(emptyList())
    }

    LaunchedEffect(Unit) {
        chatList = withContext(Dispatchers.IO) {
            ChatRepository.getChats(context)
        }
    }
    Column(
        modifier = Modifier.fillMaxSize(),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("WhatsApp")
            Row() {
                IconButton( onClick = {
                    //Open pop up
                }) {
                    Icon(imageVector = Icons.Default.MoreVert, contentDescription = "")
                }

//                IconButton( onClick = {
//
//                }) {
//                rupee icon
//                }
//                IconButton( onClick = {}) {
//                 Camera icon
//                }
                 }
        }
        SearchBar()
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(
                items = chatList,
                key = { it.id }
            ) { chat ->

                ChatCard(chat = chat)
            }
        }
    }
}