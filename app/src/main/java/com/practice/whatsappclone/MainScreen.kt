package com.practice.whatsappclone

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.sharp.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.practice.whatsappclone.presentation.navigation.NavItem
import com.practice.whatsappclone.presentation.screens.ChatListScreen
import com.practice.whatsappclone.presentation.screens.StatusScreen

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    val navItemList = listOf(
        NavItem(label = "Chats", icon = Icons.Default.Menu),
        NavItem(label = "Updates", icon = Icons.Default.Info),
        NavItem(label = "Communities", icon = Icons.Sharp.Person),
        NavItem(label = "Calls", icon = Icons.Default.Call)
    )

    var selectedIndex by remember { mutableStateOf(0) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets.safeDrawing,
        bottomBar = {
            NavigationBar {
                navItemList.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected =  selectedIndex == index,
                        onClick = {
                            selectedIndex = index
                        },
                        icon = { Icon(
                            imageVector = item.icon,
                            contentDescription = item.label,
                        ) },
                        label = {
                            Text(item.label)
                        }
                    )
                }
            }
        }) { innerPadding ->
        ContentScreen(modifier = modifier.padding(innerPadding), selectedIndex)
    }
}

@Composable
fun ContentScreen(modifier: Modifier = Modifier, selectedIndex : Int) {
    Box(modifier = modifier.fillMaxSize()) {
        when (selectedIndex) {
        0 -> ChatListScreen()
        1 -> StatusScreen()
        2 -> ChatListScreen()
        3 -> ChatListScreen()
    }
    }
}
