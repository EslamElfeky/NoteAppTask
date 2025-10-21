package com.example.noteapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "labels")
data class Label(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String
)