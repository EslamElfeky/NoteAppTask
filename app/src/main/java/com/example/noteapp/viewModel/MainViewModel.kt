package com.example.noteapp.viewModel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.noteapp.data.model.Label
import com.example.noteapp.data.model.Note
import com.example.noteapp.data.repository.NoteRepository
import com.example.noteapp.utils.ThemePreferences
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview

import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch


class MainViewModel(val repo: NoteRepository, private val context: Context) : ViewModel() {
    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query


    @OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
    val notes = _query
        .debounce(200)
        .flatMapLatest { q ->
            if (q.isBlank()) repo.getAllNotes() else repo.searchNotes(q)
        }
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())


    val labels = repo.getAllLabels()


    val isDarkMode: Flow<Boolean> = ThemePreferences.isDarkMode(context)


    fun setQuery(q: String) { _query.value = q }


    fun saveNote(note: Note, onSaved: (() -> Unit)? = null) {
        viewModelScope.launch {
            if (note.id == 0L) {
                repo.insert(note)
            } else {
                note.updatedAt = System.currentTimeMillis()
                repo.update(note)
            }
            onSaved?.invoke()
        }
    }


    fun deleteNote(note: Note, onDeleted: (() -> Unit)? = null) {
        viewModelScope.launch {
            repo.delete(note)
            onDeleted?.invoke()
        }
    }


    fun addLabel(name: String) {
        viewModelScope.launch { repo.insertLabel(Label(name = name)) }
    }


    fun deleteLabel(label: Label) {
        viewModelScope.launch { repo.deleteLabel(label) }
    }


    fun toggleDarkMode(enabled: Boolean) {
        viewModelScope.launch { ThemePreferences.setDarkMode(context, enabled) }
    }
}


class MainViewModelFactory(private val repo: NoteRepository, private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return MainViewModel(repo, context) as T
    }
}