package com.example.lesson_3.ui

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

class Pref (context: Context){
    val pref: SharedPreferences =
        context.getSharedPreferences("KEY_PREF", Context.MODE_PRIVATE)

    fun saveOnBoardShown(text: Boolean){
        pref.edit {
            putBoolean("KEY_KEY", text)
        }
    }
    fun isOnBoardShown(): Boolean{
        return pref.getBoolean("KEY_KEY", false)
    }

    fun saveNotes(notes: String) {
        pref.edit { putString("NOTES_KEY", notes) }
    }

    fun getNotes(): String {
        return pref.getString("NOTES_KEY", "") ?: ""
    }
}