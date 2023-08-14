package com.example.floorball_game_tracker.screens.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Transformations
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.floorball_game_tracker.database.games.DatabaseGame
import com.example.floorball_game_tracker.database.games.DatabaseGameDao
import com.example.floorball_game_tracker.network.GameApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import timber.log.Timber

class GameOverviewViewModel(val database: DatabaseGameDao) : ViewModel() {
    private val _gameFromApi = MutableLiveData<DatabaseGame?>()
    val gameFromApi: LiveData<DatabaseGame?>
        get() = _gameFromApi

    val games1 = database.getAllGamesAsLiveData()

    private val _games = MutableLiveData<List<DatabaseGame>>()
    val games: LiveData<List<DatabaseGame>>
        get() = _games

    private val _numberOfGames = MutableLiveData<Int>()
    val numberOfGames: LiveData<Int>
        get() = _numberOfGames

    val numberOfGamesText = Transformations.map(numberOfGames) { number ->
        number.toString()
    }

    init {
        /**
         * Hier mogen geen suspend functies aangeroepen worden
         */
        getGameFromApi()
        // initializeLiveData()
    }

    private fun getGameFromApi() {
        viewModelScope.launch {
            var getGamesDeferred = GameApiService.INSTANCE.getGames()

            try {
                var result = getGamesDeferred.await()
                Timber.i("${result.response[0]}")
                _games.value = listOf(result.response[0])

            } catch (e: Exception) {
                _games.value = listOf()
            }
        }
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
