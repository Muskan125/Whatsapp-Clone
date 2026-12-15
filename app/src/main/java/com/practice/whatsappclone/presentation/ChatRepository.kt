package com.practice.whatsappclone.presentation

import android.content.Context
import com.practice.whatsappclone.Chat
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object ChatRepository {
    fun getChats(context : Context) : List<Chat>{
        val jsonString = context.assets.open("ChatJson.json").bufferedReader().use { it.readText() }
        val listType = object : TypeToken<List<Chat>>() {}.type
        return Gson().fromJson(jsonString, listType)
    }


}