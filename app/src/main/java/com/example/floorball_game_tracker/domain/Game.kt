package com.example.floorball_game_tracker.domain

import android.os.Parcelable
import com.example.floorball_game_tracker.database.games.DatabaseGame
import kotlinx.android.parcel.Parcelize

@Parcelize
data class Game(
    val gameId: Long,
    val homeTeam: String,
    val homeTeamLogo: String,
    val awayTeam: String,
    val awayTeamLogo: String,
    var scoreHome: Int,
    var scoreAway: Int,
    var dateTime: String,
) : Parcelable

fun Game.asDatabaseModel(): DatabaseGame {
    return DatabaseGame(
        gameId = gameId,
        homeTeam = homeTeam,
        homeTeamLogo = homeTeamLogo,
        awayTeam = awayTeam,
        awayTeamLogo = awayTeamLogo,
        scoreHome = scoreHome,
        scoreAway = scoreAway,
        dateTime = dateTime
    )
}
