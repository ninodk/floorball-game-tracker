package com.example.floorball_game_tracker.screens.game

import android.app.Application
import android.os.CountDownTimer
import android.text.format.DateUtils
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Transformations
import androidx.lifecycle.viewModelScope
import com.example.floorball_game_tracker.database.games.DatabaseGame
import com.example.floorball_game_tracker.database.games.DatabaseGameDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import timber.log.Timber
import kotlin.random.Random

class GameViewModel(val database: DatabaseGameDao, application: Application) :
    AndroidViewModel(application) {

    companion object {
        // The game ends when the time is up
        private const val DONE = 0L
        // Number of milliseconds in a second
        private const val ONE_SECOND = 1000L
        private const val ONE_MINUTE = ONE_SECOND * 60
        // A game of Floorball is 60 minutes
        private const val COUNTDOWN_TIME = ONE_MINUTE * 60
    }

    private val timer: CountDownTimer

    private val _currentTime = MutableLiveData<Long>()
    val currentTime: LiveData<Long>
        get() = _currentTime

    // The String version of the current time
    val currentTimeString = Transformations.map(currentTime) { time ->
        DateUtils.formatElapsedTime(time)
    }

    var home = 0
    var away = 0

    private val _selectedGame = MutableLiveData<DatabaseGame>()
    val selectedGame: MutableLiveData<DatabaseGame>
        get() = _selectedGame

    private val _homeTeam = MutableLiveData<String>()
    val homeTeam: LiveData<String>
        get() = _homeTeam

    private val _awayTeam = MutableLiveData<String>()
    val awayTeam: LiveData<String>
        get() = _awayTeam

    private val _scoreHome = MutableLiveData<Int>()
    val scoreHome: LiveData<Int>
        get() = _scoreHome

    private val _scoreAway = MutableLiveData<Int>()
    val scoreAway: LiveData<Int>
        get() = _scoreAway

    val scoreHomeText = Transformations.map(_scoreHome) {
        "$it"
    }
    val scoreAwayText = Transformations.map(_scoreAway) {
        "$it"
    }

    private val _gameEnded = MutableLiveData<Boolean>()
    val gameEnded: LiveData<Boolean>
        get() = _gameEnded

    private val _gameStarted = MutableLiveData<Boolean>()
    val gameStarted: LiveData<Boolean>
        get() = _gameStarted

    private val _gamePaused = MutableLiveData<Boolean>()
    val gamePaused: LiveData<Boolean>
        get() = _gamePaused

    init {
        Timber.i("init from gameViewModel is called")
        timer = object : CountDownTimer(COUNTDOWN_TIME, ONE_SECOND) {
            override fun onTick(millisUntilFinished: Long) {
                _currentTime.value = (millisUntilFinished / ONE_SECOND)
            }

            override fun onFinish() {
                _currentTime.value = DONE
                _gameEnded.value = true
                _gameStarted.value = false
            }
        }

    }

    fun initializeGame(gameId: Long) {
        viewModelScope.launch {
            _gameStarted.value = false
            _gamePaused.value = false
            _gameEnded.value = false
            _selectedGame.value = getCurrentGameFromDatabase(gameId)
            _homeTeam.value = _selectedGame.value?.homeTeam
            _awayTeam.value = _selectedGame.value?.awayTeam
            _scoreHome.value = _selectedGame.value?.scoreHome?.toInt() ?: 0
            _scoreAway.value = _selectedGame.value?.scoreAway?.toInt() ?: 0

        }
    }

    fun startGame() {
        timer.start()
        _gameStarted.value = true
    }

    fun pauseGame() {
        _gamePaused.value = true
        timer.cancel()
    }

    fun endGame() {
        timer.onFinish()
        _selectedGame.value?.scoreHome = scoreHomeText.value.toString()
        _selectedGame.value?.scoreAway = scoreAwayText.value.toString()
        saveGame()
    }

    private fun saveGame() {
        viewModelScope.launch {
            selectedGame.value?.let { finishGameAndSaveToDatabase(it) }
        }
    }

    fun goalHomeTeam() {
        home++
        _scoreHome.value = home
    }

    fun goalAwayTeam() {
        away++
        _scoreAway.value = away
    }

    // Suspend functions
    private suspend fun getCurrentGameFromDatabase(currentGameId: Long): DatabaseGame? {
        return withContext(Dispatchers.IO) {
            database.get(currentGameId)
        }
    }

    private suspend fun finishGameAndSaveToDatabase(game: DatabaseGame) {
        return withContext(Dispatchers.IO) {
            database.update(game)
        }
    }
}
