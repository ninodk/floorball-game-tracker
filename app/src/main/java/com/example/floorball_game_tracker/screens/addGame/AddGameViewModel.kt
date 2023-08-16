package com.example.floorball_game_tracker.screens.addGame

import android.app.Application
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.floorball_game_tracker.database.FloorballDatabase
import com.example.floorball_game_tracker.domain.Game
import com.example.floorball_game_tracker.repository.GameRepository
import com.example.floorball_game_tracker.utils.formatDateTimeToLocal
import kotlinx.coroutines.launch

class AddGameViewModel(application: Application) : AndroidViewModel(application) {

    private val database = FloorballDatabase.getInstance(application.applicationContext)
    private val gameRepository = GameRepository(database)

    private val _saveEvent = MutableLiveData<Boolean>()
    val saveEvent: LiveData<Boolean>
        get() = _saveEvent

    private val _chooseDateEvent = MutableLiveData<Boolean>()
    val chooseDateEvent: LiveData<Boolean>
        get() = _chooseDateEvent

    init {
        _saveEvent.value = false
        _chooseDateEvent.value = false
    }

    fun saveGameClick() {
        _saveEvent.value = true
    }

    fun saveEventDone() {
        _saveEvent.value = false
    }

    fun chooseDateClick() {
        _chooseDateEvent.value = true
    }

    fun chooseDateDone() {
        _chooseDateEvent.value = false
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun saveGame(homeTeam: String, awayTeam: String, dateTime: Long) {
        viewModelScope.launch {
            val parsedDateTime = formatDateTimeToLocal(dateTime)
            val game = Game(0L, homeTeam, "", awayTeam, "", 0, 0, parsedDateTime)
            gameRepository.saveGameToDatabase(game)
        }
    }
}
