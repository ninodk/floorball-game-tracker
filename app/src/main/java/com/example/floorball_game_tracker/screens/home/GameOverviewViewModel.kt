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

enum class GameApiStatus { LOADING, ERROR, DONE }

class GameOverviewViewModel(val database: DatabaseGameDao) : ViewModel() {
    val games = database.getAllGamesAsLiveData()

    private val _gamesFromAPI = MutableLiveData<List<DatabaseGame>>()
    val gamesFromAPI: LiveData<List<DatabaseGame>>
        get() = _gamesFromAPI

    private val _status = MutableLiveData<GameApiStatus>()
    val status: LiveData<GameApiStatus>
        get() = _status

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
        //getGameFromApi()
        initializeLiveData()
    }

    private fun getGameFromApi() {
        viewModelScope.launch {
            var getGamesDeferred = GameApiService.INSTANCE.getGames()

            try {
                _status.value = GameApiStatus.LOADING
                var result = getGamesDeferred.await()
                _status.value = GameApiStatus.DONE
                Timber.i("${result.response[0]}")
                _gamesFromAPI.value = listOf(result.response[0])

            } catch (e: Exception) {
                _status.value = GameApiStatus.ERROR
                _gamesFromAPI.value = listOf()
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
