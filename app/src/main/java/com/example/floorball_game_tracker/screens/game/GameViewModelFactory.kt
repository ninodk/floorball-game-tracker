package com.example.floorball_game_tracker.screens.game

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.floorball_game_tracker.domain.Game

class GameViewModelFactory(private val selectedGame: Game, private val application: Application) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(GameViewModel::class.java)) {
            return GameViewModel(selectedGame, application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
