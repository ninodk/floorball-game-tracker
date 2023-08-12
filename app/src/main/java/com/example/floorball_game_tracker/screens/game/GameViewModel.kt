package com.example.floorball_game_tracker.screens.game

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Transformations
import androidx.lifecycle.ViewModel
import timber.log.Timber
import kotlin.random.Random

class GameViewModel : ViewModel() {
    var home = 0
    var away = 0

    private val teams = listOf(
        "Juventus Wizards",
        "Stimulo Spartans",
        "Atom Eagles",
        "TMD Aalst Black",
        "Fireballs Tielt",
        "RLH La Hulpe",
        "Tornado Brussels"
    )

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
        newGame()
    }

    private fun newGame() {
        _gameStarted.value = false
        _gamePaused.value = false
        _gameEnded.value = false
        _scoreHome.value = 0
        _scoreAway.value = 0
        getRandomTeams()
    }

    fun startGame() {
        // TODO: Start Timer
        _gameStarted.value = true
    }

    private fun getRandomTeams() {
        var randomListNumber = Random.nextInt(teams.size)
        _homeTeam.value = teams[randomListNumber]
        randomListNumber = randomListNumber.plus(1).mod(teams.size)
        _awayTeam.value = teams[randomListNumber]
    }

    fun pauseGame() {
        // TODO: timer pauze
        _gamePaused.value = true
    }

    fun endGame() {
        // TODO: timer stop
        _gameEnded.value = true
        _gameStarted.value = false
    }

    fun goalHomeTeam() {
        home++
        _scoreHome.value = home
    }

    fun goalAwayTeam() {
        away++
        _scoreAway.value = away
    }
}
