package com.example.floorball_game_tracker.screens.home

import androidx.lifecycle.ViewModel
import com.example.floorball_game_tracker.database.games.DatabaseGameDao

class GameOverviewViewModel(val database: DatabaseGameDao) : ViewModel() {
    val games = database.getAllGamesAsLiveData()
}
