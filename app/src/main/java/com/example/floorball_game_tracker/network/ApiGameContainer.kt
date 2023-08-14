package com.example.floorball_game_tracker.network

import com.example.floorball_game_tracker.database.games.DatabaseGame

data class ApiGameContainer(
    val response: List<DatabaseGame>
)

// Extensie functie
fun ApiGameContainer.asDatabaseModel(): Array<DatabaseGame> {
    return response.map {
        DatabaseGame(
            homeTeam = it.homeTeam,
            awayTeam = it.awayTeam,
            scoreHome = it.scoreHome,
            scoreAway = it.scoreAway,
        )
    }.toTypedArray() // database model moet met een array werken om vararg te kunnen gebruiken
}
