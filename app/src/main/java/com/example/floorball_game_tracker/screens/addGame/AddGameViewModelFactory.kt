package com.example.floorball_game_tracker.screens.addGame

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.floorball_game_tracker.database.games.DatabaseGameDao

class AddGameViewModelFactory(
    private val database: DatabaseGameDao,
    private val application: Application
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AddGameViewModel::class.java)) {
            return AddGameViewModel(database, application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
