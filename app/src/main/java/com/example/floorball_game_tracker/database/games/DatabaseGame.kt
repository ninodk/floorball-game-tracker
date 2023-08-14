package com.example.floorball_game_tracker.database.games

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.floorball_game_tracker.domain.Game
import com.squareup.moshi.Json

@Entity(tableName = "floorball_game_table")
data class DatabaseGame(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "game_id")
    var gameId: Long = 0L,

    @ColumnInfo(name = "homeTeam")
    @Json(name = "date")
    var homeTeam: String = "",

    @ColumnInfo(name = "awayTeam")
    @Json(name = "time")
    var awayTeam: String = "",

    @ColumnInfo(name = "scoreAway")
    var scoreAway: String = "",

    @ColumnInfo(name = "scoreHome")
    var scoreHome: String = ""
)
//extensie functie
fun List<DatabaseGame>.asDomainModel() : List<Game> {
    return map {
        Game(
            homeTeam = it.homeTeam,
            awayTeam = it.awayTeam,
            homeScore = it.scoreHome.toInt(),
            awayScore = it.scoreAway.toInt()
        )
    }
}
