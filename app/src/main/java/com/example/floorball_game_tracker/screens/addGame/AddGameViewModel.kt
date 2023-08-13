package com.example.floorball_game_tracker.screens.addGame

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.floorball_game_tracker.database.games.DatabaseGame
import com.example.floorball_game_tracker.database.games.DatabaseGameDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class AddGameViewModel(val database: DatabaseGameDao, application: Application) :
    AndroidViewModel(application) {

    private val _saveEvent = MutableLiveData<Boolean>()
    val saveEvent: LiveData<Boolean>
        get() = _saveEvent

    init {
        _saveEvent.value = false
    }

    fun saveGameClick() {
        _saveEvent.value = true
    }

    fun saveEventDone() {
        _saveEvent.value = false
    }

    fun saveGame(homeTeam: String, awayTeam: String) {
        viewModelScope.launch {
            val game = DatabaseGame()
            game.homeTeam = homeTeam
            game.awayTeam = awayTeam
            game.scoreHome = "0"
            game.scoreAway = "0"
            saveGameToDatabase(game)
        }
    }

    private suspend fun saveGameToDatabase(game: DatabaseGame) {
        return withContext(Dispatchers.IO) {
            database.insert(game)
        }
    }
}
