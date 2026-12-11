package com.practice.whatsappclone.ui.theme.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.practice.whatsappclone.ui.theme.presentation.components.ChatCard

@Composable
fun ChatListScreen() {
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
        ChatCard()
    }
}