package com.example.noteapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.noteapp.data.deo.LabelDao
import com.example.noteapp.data.deo.NoteDao
import com.example.noteapp.data.model.Label
import com.example.noteapp.data.model.Note




@Database(entities = [Note::class, Label::class], version = 1, exportSchema = false)
abstract class AppDatabase: RoomDatabase() {
    abstract fun noteDao(): NoteDao
    abstract fun labelDao(): LabelDao


    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null


        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val inst = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "note_db"
                ).build()
                INSTANCE = inst
                inst
            }
        }
    }
}