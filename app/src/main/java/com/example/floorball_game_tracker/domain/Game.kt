package com.example.floorball_game_tracker.domain

import android.os.Build
import android.os.Parcelable
import androidx.annotation.RequiresApi
import com.example.floorball_game_tracker.database.games.DatabaseGame
import com.example.floorball_game_tracker.utils.formatDateTimeFromISO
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

@RequiresApi(Build.VERSION_CODES.O)
fun Game.asDatabaseModel(): DatabaseGame {
    return DatabaseGame(
        gameId = gameId,
        homeTeam = homeTeam,
        homeTeamLogo = homeTeamLogo,
        awayTeam = awayTeam,
        awayTeamLogo = awayTeamLogo,
        scoreHome = scoreHome,
        scoreAway = scoreAway,
        dateTime = formatDateTimeFromISO(dateTime)
    )
}
