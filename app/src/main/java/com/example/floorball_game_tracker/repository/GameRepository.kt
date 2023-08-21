package com.example.floorball_game_tracker.repository

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.LiveData
import androidx.lifecycle.Transformations
import com.example.floorball_game_tracker.database.FloorballDatabase
import com.example.floorball_game_tracker.database.games.DatabaseGame
import com.example.floorball_game_tracker.database.games.asDomainModel
import com.example.floorball_game_tracker.domain.Game
import com.example.floorball_game_tracker.domain.asDatabaseModel
import com.example.floorball_game_tracker.network.GameApiService
import com.example.floorball_game_tracker.network.asDatabaseModel
import com.example.floorball_game_tracker.utils.formatStringToLocalDateTime
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.time.LocalDateTime

@RequiresApi(Build.VERSION_CODES.O)
class GameRepository(private val database: FloorballDatabase) : IGameRepository {

    /**
     * LiveData database game objecten van de database omzetten in domein objecten met transformations
     */

    val games: LiveData<List<Game>> =
        Transformations.map(database.databaseGameDao.getAllGamesAsLiveData()) {
            it.asDomainModel()
        }
    /**
     * refreshGames() - request naar API en nieuwe versie bewaren in db
     */
    override suspend fun refreshGames() {
        withContext(Dispatchers.IO) {
            val games = GameApiService.INSTANCE.getGames().await()
            // * - kotlin spread operator, spreads de array in verschillende velden
            // converteerd een lijst van games naar het vararg type
            database.databaseGameDao.insertAll(*games.asDatabaseModel())
        }
    }
    override suspend fun saveGameToDatabase(game: Game) {
        withContext(Dispatchers.IO) {
            database.databaseGameDao.insert(game.asDatabaseModel())
        }
    }
    override suspend fun getCurrentGameFromDatabase(currentGameId: Long): DatabaseGame? {
        return withContext(Dispatchers.IO) {
            database.databaseGameDao.get(currentGameId)
        }
    }
    override suspend fun finishGameAndSaveToDatabase(game: Game) {
        withContext(Dispatchers.IO) {
            database.databaseGameDao.update(game.asDatabaseModel())
        }
    }

    override fun getGamesForToday(): LiveData<List<Game>>? {
        val currentDate = LocalDateTime.now()
        val gamesForToday = Transformations.map(games) { gameList ->
            gameList.filter { game ->
                val gameDate = formatStringToLocalDateTime(game.dateTime)
                gameDate.toLocalDate() == currentDate.toLocalDate()
            }
        }
        return gamesForToday
    }

    override fun getGamesForTomorrow(): LiveData<List<Game>>? {
        val tomorrowDate = LocalDateTime.now().plusDays(1).toLocalDate()
        val gamesForTomorrow = Transformations.map(games) { gameList ->
            gameList.filter { game ->
                val gameDate = formatStringToLocalDateTime(game.dateTime)
                gameDate.toLocalDate() == tomorrowDate
            }
        }
        return gamesForTomorrow
    }
}
