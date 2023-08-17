package com.example.floorball_game_tracker.screens.game

import android.app.Application
import android.os.Build
import android.os.CountDownTimer
import android.text.format.DateUtils
import androidx.annotation.RequiresApi
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Transformations
import androidx.lifecycle.viewModelScope
import com.example.floorball_game_tracker.database.FloorballDatabase
import com.example.floorball_game_tracker.domain.Game
import com.example.floorball_game_tracker.repository.GameRepository
import kotlinx.coroutines.launch
import timber.log.Timber

@RequiresApi(Build.VERSION_CODES.O)
class GameViewModel(game: Game, application: Application) :
    AndroidViewModel(application) {

    private val database = FloorballDatabase.getInstance(application.applicationContext)
    private val repository = GameRepository(database)

    companion object {
        // The game ends when the time is up
        private const val DONE = 0L

        // Number of milliseconds in a second
        private const val ONE_SECOND = 1000L
        private const val ONE_MINUTE = ONE_SECOND * 60L

        // A game of Floorball is 60 minutes
        private const val COUNTDOWN_TIME = ONE_MINUTE * 60L
    }

    // private val timer: CountDownTimer

    private val _currentTime = MutableLiveData<Long>()
    val currentTime: LiveData<Long>
        get() = _currentTime

    // The String version of the current time
    val currentTimeString = Transformations.map(currentTime) { time ->
        DateUtils.formatElapsedTime(time)
    }

    var home = 0
    var away = 0

    private val _selectedGame = MutableLiveData<Game>()
    val selectedGame: LiveData<Game>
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

    var timer: CountDownTimer? = null

    private val _expired = MutableLiveData<Boolean>()
    val expired: LiveData<Boolean>
        get() = _expired

    init {
        Timber.i("init from gameViewModel is called")
        _selectedGame.value = game
        initializeGame()
    }

    private fun initializeGame() {
        _gameStarted.value = false
        _gamePaused.value = false
        _gameEnded.value = false
        _scoreHome.value = _selectedGame.value!!.scoreHome
        _scoreAway.value = _selectedGame.value!!.scoreAway
    }

    fun startGame() {
        startTimer()
        _gameStarted.value = true
    }
    fun startTimer() {
        timer?.cancel()
        timer = null
        timer = object : CountDownTimer(COUNTDOWN_TIME, ONE_SECOND) {
            override fun onTick(millisUntilFinished: Long) {
                _currentTime.value = (millisUntilFinished / ONE_SECOND)
            }
            override fun onFinish() {
                _currentTime.value = DONE
                _expired.value = true
                endGame()
            }
        }
        timer?.start()
    }

    fun stopTimer() {
        timer?.cancel()
    }

    fun pauseGame() {
        timer?.cancel()
        _gamePaused.value = true
    }

    fun endGame() {
        stopTimer()
        _gameEnded.value = true
        _gameStarted.value = false
        _gamePaused.value = false
        saveGame()
    }

    private fun saveGame() {
        viewModelScope.launch {
            _selectedGame.value!!.scoreHome = _scoreHome.value!!
            _selectedGame.value!!.scoreAway = _scoreAway.value!!
            _selectedGame.value!!.let { repository.finishGameAndSaveToDatabase(it) }
        }
    }

    fun goalHomeTeam() {
        _scoreHome.value = _scoreHome.value!!.plus(1)
    }

    fun goalAwayTeam() {
        _scoreAway.value = _scoreAway.value!!.plus(1)
    }
}
