package com.example.lesson_3.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "notes_list")
data class NotesModel(
    @PrimaryKey(autoGenerate = true)
    val id: Int? = null,
    val title: String,
    val description: String,
    val date: String

)