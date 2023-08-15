package com.example.floorball_game_tracker.domain

import com.example.floorball_game_tracker.database.games.DatabaseGame

data class Game(
    val gameId: Long,
    val homeTeam: String,
    val awayTeam: String,
    val homeScore: String,
    val awayScore: String
)
fun Game.asDatabaseModel(): DatabaseGame {
    return DatabaseGame(
        homeTeam = homeTeam,
        awayTeam = awayTeam,
        scoreHome = homeScore,
        scoreAway = awayScore
    )
}
