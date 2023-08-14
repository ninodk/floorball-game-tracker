package com.example.floorball_game_tracker.network

import com.example.floorball_game_tracker.database.games.DatabaseGame

data class ApiGame(
    val response: List<DatabaseGame>
)
