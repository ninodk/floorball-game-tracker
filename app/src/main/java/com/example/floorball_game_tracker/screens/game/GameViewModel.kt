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

    init {
        Timber.i("init from gameViewModel is called")
        _scoreHome.value = 0
        _scoreAway.value = 0
    }

    fun startGame() {
        _homeTeam.value = getRandomTeam()
        do {
            _awayTeam.value = getRandomTeam()
        } while (homeTeam == awayTeam)
    }

    private fun getRandomTeam(): String {
        var randomListNumber = Random.nextInt(teams.size)
        return teams[randomListNumber]
    }

    fun pauzeGame() {
        // TODO: timer pauze
    }

    fun endGame() {
        // TODO: timer stop
        _gameEnded.value = true
    }

    fun goalHomeTeam() {
        home++
        _scoreHome.value = home
        Timber.i("${_scoreHome.value}")
    }

    fun goalAwayTeam() {
        away++
        _scoreAway.value = away
    }
}
