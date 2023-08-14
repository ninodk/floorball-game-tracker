package com.example.floorball_game_tracker.screens.home

import android.app.Application
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Transformations
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.floorball_game_tracker.database.FloorballDatabase
import com.example.floorball_game_tracker.database.games.DatabaseGame
import com.example.floorball_game_tracker.repository.GameRepository
import kotlinx.coroutines.launch

enum class GameApiStatus { LOADING, ERROR, DONE }

class GameOverviewViewModel(application: Application) : ViewModel() {
    private val database = FloorballDatabase.getInstance(application.applicationContext)
    private val gameRepository = GameRepository(database)

    val games = gameRepository.games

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
        // getGameFromApi()
        initializeData()
    }

//    private fun getGameFromApi() {
//        viewModelScope.launch {
//            var getGamesDeferred = GameApiService.INSTANCE.getGames()
//
//            try {
//                _status.value = GameApiStatus.LOADING
//                var result = getGamesDeferred.await()
//                _status.value = GameApiStatus.DONE
//                Timber.i("${result.response[0]}")
//                _gamesFromAPI.value = listOf(result.response[0])
//
//            } catch (e: Exception) {
//                _status.value = GameApiStatus.ERROR
//                _gamesFromAPI.value = listOf()
//            }
//        }
//    }

    private fun initializeData() {
        viewModelScope.launch {
            _status.value = GameApiStatus.LOADING
            gameRepository.refreshGames()
            _numberOfGames.value = gameRepository.games.value?.size
            _status.value = GameApiStatus.DONE
        }
    }

//    private suspend fun getNumberOfGamesFromDatabase(): Int {
//        return withContext(Dispatchers.IO) {
//            database.numberOfGames()
//        }
//    }
}
