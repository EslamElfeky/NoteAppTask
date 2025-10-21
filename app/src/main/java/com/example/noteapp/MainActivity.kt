package com.example.noteapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.noteapp.data.AppDatabase
import com.example.noteapp.data.repository.NoteRepository
import com.example.noteapp.ui.theme.NoteAppTheme
import com.example.noteapp.ui.theme.NoteTheme
import com.example.noteapp.utils.ui.navigation.AppNavHost
import com.example.noteapp.viewModel.MainViewModel
import com.example.noteapp.viewModel.MainViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        val db = AppDatabase.getDatabase(applicationContext)
        val repo = NoteRepository(db)
        val factory = MainViewModelFactory(repo, applicationContext)


        val vm = ViewModelProvider(this, factory)[MainViewModel::class.java]


        setContent {
            val darkTheme = vm.isDarkMode.collectAsStateWithLifecycle( initialValue = true).value
            NoteTheme (darkTheme = darkTheme) {
                AppNavHost(vm)
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    NoteAppTheme {
        Greeting("Android")
    }
}