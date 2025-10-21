package com.example.noteapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.noteapp.data.model.Note
import com.example.noteapp.viewModel.MainViewModel

import kotlinx.coroutines.launch


@Composable
fun NoteEditScreen(vm: MainViewModel, noteId: Long, onBack: () -> Unit) {
    val scope = rememberCoroutineScope()
    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }
    var labelId by remember { mutableStateOf<Long?>(null) }


    LaunchedEffect(noteId) {
        if (noteId != 0L) {
            val n = vm.repo.getNoteById(noteId)
            n?.let { title = it.title; content = it.content; labelId = it.labelId }
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Title") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = content,
                onValueChange = { content = it },
                label = { Text("Content") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
            )
            Spacer(Modifier.height(16.dp))
            Row {
                Button(onClick = {
                    scope.launch {
                        val note = Note(
                            id = if (noteId == 0L) 0 else noteId,
                            title = title,
                            content = content,
                            labelId = labelId
                        )
                        vm.saveNote(note) { onBack() }
                    }
                }) {
                    Text("Save")
                }


                Spacer(Modifier.width(8.dp))


                if (noteId != 0L) Button(onClick = {
                    scope.launch {
                        vm.repo.getNoteById(noteId)?.let { vm.deleteNote(it) { onBack() } }
                    }
                }) { Text("Delete") }


                Spacer(Modifier.weight(1f))


                Button(onClick = onBack) { Text("Cancel") }
            }
        }
    }
}