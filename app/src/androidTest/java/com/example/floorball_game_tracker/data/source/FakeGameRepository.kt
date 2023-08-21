package com.example.floorball_game_tracker.data.source

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Transformations
import androidx.work.ListenableWorker.Result.Success
import com.example.floorball_game_tracker.database.games.DatabaseGame
import com.example.floorball_game_tracker.database.games.asDomainModel
import com.example.floorball_game_tracker.domain.Game
import com.example.floorball_game_tracker.domain.asDatabaseModel
import com.example.floorball_game_tracker.repository.IGameRepository
import com.example.floorball_game_tracker.utils.formatStringToLocalDateTime
import java.time.LocalDateTime

class FakeGameRepository: IGameRepository {
    var gamesServiceData: LinkedHashMap<String, DatabaseGame> = LinkedHashMap()

    private val observableGames = MutableLiveData<List<DatabaseGame>>()

    private fun getGames(): List<DatabaseGame> {
        return gamesServiceData.values.toList()
    }
    fun reset() {
        observableGames.value = null
    }
    override suspend fun refreshGames() {
        observableGames.value = getGames()
    }

    override suspend fun saveGameToDatabase(game: Game) {
        gamesServiceData[game.gameId.toString()] = game.asDatabaseModel()
    }

    override suspend fun getCurrentGameFromDatabase(currentGameId: Long): DatabaseGame? {
        gamesServiceData[currentGameId.toString()]?.let {
            return it
        }
        return null
    }

    override suspend fun finishGameAndSaveToDatabase(game: Game) {
        gamesServiceData[game.gameId.toString()] = game.asDatabaseModel()
    }

    override fun getGamesForToday(): LiveData<List<Game>>? {
        val currentDate = LocalDateTime.now()
        val gamesForToday = Transformations.map(observableGames) { gameList ->
            gameList.filter { game ->
                val gameDate = formatStringToLocalDateTime(game.dateTime)
                gameDate.toLocalDate() == currentDate.toLocalDate()
            }.asDomainModel()
        }
        return gamesForToday
    }

    override fun getGamesForTomorrow(): LiveData<List<Game>>? {
        val tomorrowDate = LocalDateTime.now().plusDays(1).toLocalDate()
        val gamesForTomorrow = Transformations.map(observableGames) { gameList ->
            gameList.filter { game ->
                val gameDate = formatStringToLocalDateTime(game.dateTime)
                gameDate.toLocalDate() == tomorrowDate
            }.asDomainModel()
        }
        return gamesForTomorrow
    }


}