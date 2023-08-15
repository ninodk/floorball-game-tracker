package com.example.floorball_game_tracker.domain

import android.os.Parcelable
import com.example.floorball_game_tracker.database.games.DatabaseGame
import kotlinx.android.parcel.Parcelize

@Parcelize
data class Game(
    val gameId: Long,
    val homeTeam: String,
    val awayTeam: String,
    var scoreHome: String,
    var scoreAway: String
) : Parcelable

fun Game.asDatabaseModel(): DatabaseGame {
    return DatabaseGame(
        homeTeam = homeTeam,
        awayTeam = awayTeam,
        scoreHome = scoreHome,
        scoreAway = scoreAway
    )
}
