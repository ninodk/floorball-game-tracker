package com.example.floorball_game_tracker.domain

import com.example.floorball_game_tracker.database.games.DatabaseGame

data class Game(
    val gameId: Long,
    val homeTeam: String,
    val awayTeam: String,
    val scoreHome: String,
    val scoreAway: String
)
fun Game.asDatabaseModel(): DatabaseGame {
    return DatabaseGame(
        homeTeam = homeTeam,
        awayTeam = awayTeam,
        scoreHome = scoreHome,
        scoreAway = scoreAway
    )
}
