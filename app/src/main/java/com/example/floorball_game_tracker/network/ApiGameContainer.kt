package com.example.floorball_game_tracker.network

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.floorball_game_tracker.database.games.DatabaseGame
import com.example.floorball_game_tracker.utils.parseAPIdates
import com.squareup.moshi.Json

data class ApiGameContainer(
    val response: List<ApiGame>
)

data class ApiGame(
    @Json(name= "id")
    var apiGameId: Long,
    @Json(name = "date")
    var dateTime: String,
    var teams: ApiTeam,
    var scores: ApiScores,

    )

data class ApiTeam(
    @Json(name = "home")
    var home: ApiHome,

    @Json(name = "away")
    var away: ApiAway,
)

data class ApiHome(
    @Json(name = "name")
    var homeTeam: String,

    @Json(name = "logo")
    var homeLogo: String
)

data class ApiAway(
    @Json(name = "name")
    var awayTeam: String,

    @Json(name = "logo")
    var awayLogo: String
)
data class ApiScores(
    @Json(name = "home")
    var scoreHome: Int,

    @Json(name = "away")
    var scoreAway: Int
)

// Extensie functie
@RequiresApi(Build.VERSION_CODES.O)
fun ApiGameContainer.asDatabaseModel(): Array<DatabaseGame> {
    return response.map {
        DatabaseGame(
            gameId = it.apiGameId,
            homeTeam = it.teams.home.homeTeam,
            homeTeamLogo = it.teams.home.homeLogo,
            awayTeam = it.teams.away.awayTeam,
            awayTeamLogo = it.teams.away.awayLogo,
            scoreHome = it.scores.scoreHome,
            scoreAway = it.scores.scoreAway,
            dateTime = parseAPIdates(it.dateTime)
        )
    }.toTypedArray() // database model moet met een array werken om vararg te kunnen gebruiken
}
