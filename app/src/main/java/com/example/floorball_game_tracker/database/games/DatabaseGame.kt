package com.example.floorball_game_tracker.database.games

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.floorball_game_tracker.domain.Game

@Entity(tableName = "floorball_game_table")
data class DatabaseGame(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "game_id")
    var gameId: Long = 0L,

    @ColumnInfo(name = "homeTeam")
    var homeTeam: String,

    @ColumnInfo(name = "homeTeamLogo")
    var homeTeamLogo: String,

    @ColumnInfo(name = "awayTeam")
    var awayTeam: String,

    @ColumnInfo(name = "awayTeamLogo")
    var awayTeamLogo: String,

    @ColumnInfo(name = "scoreHome")
    var scoreHome: Int,

    @ColumnInfo(name = "scoreAway")
    var scoreAway: Int,

    @ColumnInfo(name = "dateTime")
    var dateTime: String,

)

// extensie functie
fun List<DatabaseGame>.asDomainModel(): List<Game> {
    return map {
        Game(
            gameId = it.gameId,
            homeTeam = it.homeTeam,
            homeTeamLogo = it.homeTeamLogo,
            awayTeam = it.awayTeam,
            awayTeamLogo = it.awayTeamLogo,
            scoreHome = it.scoreHome,
            scoreAway = it.scoreAway,
            dateTime = it.dateTime
        )
    }
}
