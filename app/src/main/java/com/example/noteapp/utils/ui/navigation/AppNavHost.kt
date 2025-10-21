package com.example.noteapp.utils.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.noteapp.screens.NoteEditScreen
import com.example.noteapp.screens.NotesScreen
import com.example.noteapp.viewModel.MainViewModel


@Composable
fun AppNavHost(vm: MainViewModel) {
    val navController = rememberNavController()


    NavHost(navController = navController, startDestination = "notes") {
        composable("notes") {
            NotesScreen(vm, onAdd = { navController.navigate("edit/0") }, onEdit = { id -> navController.navigate("edit/$id") })
        }
        composable("edit/{noteId}", arguments = listOf(navArgument("noteId") { type = NavType.LongType })) { backStackEntry ->
            val id = backStackEntry.arguments?.getLong("noteId") ?: 0L
            NoteEditScreen(vm, noteId = id, onBack = { navController.popBackStack() })
        }
    }
}