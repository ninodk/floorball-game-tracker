package com.example.floorball_game_tracker.network

import com.example.floorball_game_tracker.database.games.DatabaseGame
import com.squareup.moshi.Json

data class ApiGameContainer(
    val response: List<DatabaseGame>
)
data class ApiGame(
    var gameId: Long = 0L,

    @Json(name = "date")
    var homeTeam: String = "",

    @Json(name = "time")
    var awayTeam: String = "",

    var scoreHome: String = "",

    var scoreAway: String = "",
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
