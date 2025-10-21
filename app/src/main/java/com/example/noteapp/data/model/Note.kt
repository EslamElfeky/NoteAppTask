package com.example.noteapp.data.model



import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey


@Entity(
    tableName = "notes",
    foreignKeys = [ForeignKey(entity = Label::class,
        parentColumns = ["id"],
        childColumns = ["labelId"],
        onDelete = ForeignKey.SET_NULL)],
    indices = [Index("labelId")]
)
data class Note(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    var title: String,
    var content: String,
    var updatedAt: Long = System.currentTimeMillis(),
    var labelId: Long? = null
)
