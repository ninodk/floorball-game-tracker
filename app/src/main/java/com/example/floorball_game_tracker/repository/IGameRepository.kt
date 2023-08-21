package com.example.floorball_game_tracker.repository

import androidx.lifecycle.LiveData
import com.example.floorball_game_tracker.database.games.DatabaseGame
import com.example.floorball_game_tracker.domain.Game

interface IGameRepository {

    suspend fun refreshGames()

    suspend fun saveGameToDatabase(game: Game)

    suspend fun getCurrentGameFromDatabase(currentGameId: Long): DatabaseGame?

    suspend fun finishGameAndSaveToDatabase(game: Game)

    fun getGamesForToday(): LiveData<List<Game>>?

    fun getGamesForTomorrow(): LiveData<List<Game>>?
}
