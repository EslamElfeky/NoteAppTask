package com.example.noteapp.data.repository

import com.example.noteapp.data.AppDatabase
import com.example.noteapp.data.model.Label
import com.example.noteapp.data.model.Note
import kotlinx.coroutines.flow.Flow


class NoteRepository(private val db: AppDatabase) {
    private val noteDao = db.noteDao()
    private val labelDao = db.labelDao()


    fun getAllNotes(): Flow<List<Note>> = noteDao.getAllNotes()
    fun searchNotes(query: String): Flow<List<Note>> = noteDao.searchNotes("%$query%")
    suspend fun getNoteById(id: Long) = noteDao.getNoteById(id)
    suspend fun insert(note: Note) = noteDao.insert(note)
    suspend fun update(note: Note) = noteDao.update(note)
    suspend fun delete(note: Note) = noteDao.delete(note)


    fun getAllLabels() = labelDao.getAllLabels()
    suspend fun insertLabel(label: Label) = labelDao.insert(label)
    suspend fun deleteLabel(label: Label) = labelDao.delete(label)
}