package com.example.floorball_game_tracker.screens.addGame

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.floorball_game_tracker.database.FloorballDatabase
import com.example.floorball_game_tracker.domain.Game
import com.example.floorball_game_tracker.repository.GameRepository
import kotlinx.coroutines.launch

class AddGameViewModel(application: Application) : AndroidViewModel(application) {

    private val database = FloorballDatabase.getInstance(application.applicationContext)
    private val gameRepository = GameRepository(database)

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
            val game = Game(0L, homeTeam, "", awayTeam, "", 1, 2, "2020-09-06T13:30:00+00:00")
            gameRepository.saveGameToDatabase(game)
        }
    }
}
