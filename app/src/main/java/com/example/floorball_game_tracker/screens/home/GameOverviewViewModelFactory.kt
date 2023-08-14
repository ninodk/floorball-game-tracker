package com.example.floorball_game_tracker.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.floorball_game_tracker.database.games.DatabaseGameDao

class GameOverviewViewModelFactory(private val dataSource: DatabaseGameDao) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(GameOverviewViewModel::class.java)) {
            return GameOverviewViewModel(dataSource) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
