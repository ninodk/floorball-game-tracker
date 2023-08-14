package com.example.floorball_game_tracker.screens.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Transformations
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.floorball_game_tracker.database.games.DatabaseGameDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class GameOverviewViewModel(val database: DatabaseGameDao) : ViewModel() {
    val games = database.getAllGamesAsLiveData()

    private val _numberOfGames = MutableLiveData<Int>()
    val numberOfGames: LiveData<Int>
        get() = _numberOfGames

    val numberOfGamesText = Transformations.map(numberOfGames) { number ->
        number.toString()
    }

    init {
        initializeLiveData()
    }

    fun initializeLiveData() {
        viewModelScope.launch {
            _numberOfGames.value = getNumberOfGamesFromDatabase()
        }
    }

    private suspend fun getNumberOfGamesFromDatabase(): Int {
        return withContext(Dispatchers.IO) {
            database.numberOfGames()
        }
    }
}
