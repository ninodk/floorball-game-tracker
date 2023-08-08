package com.example.floorball_game_tracker.screens.game

import kotlin.random.Random

class GameBook {
    var scoreHome = 0
    var scoreAway = 0
    var scoreHomeText = "0"
    var scoreAwayText = "0"

    var homeTeam = ""
    var awayTeam = ""

    val teams = listOf(
        "Juventus Wizards",
        "Stimulo Spartans",
        "Atom Eagles",
        "TMD Aalst Black",
        "Fireballs Tielt",
        "RLH La Hulpe",
        "Tornado Brussels"
    )
    fun getRandomTeam(): String {
        var randomListNumber = Random.nextInt(teams.size)
        return teams[randomListNumber]
    }
    fun newGame() {
        homeTeam = getRandomTeam()
        do {
            awayTeam = getRandomTeam()
        } while (homeTeam == awayTeam)
    }
    fun updateHomeScore() {
        scoreHome++
        scoreHomeText = "$scoreHome"
    }
    fun updateAwayScore() {
        scoreAway++
        scoreAwayText = "$scoreAway"
    }
}
