package com.example.lesson_3.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.lesson_3.data.models.NotesModel


@Database(entities = [NotesModel::class], version = 1)
abstract class AppDataBase : RoomDatabase(){



}