package com.example.floorball_game_tracker.domain

data class Game(
    val gameId: Long,
    val homeTeam: String,
    val awayTeam: String,
    val homeScore: String,
    val awayScore: String
)
