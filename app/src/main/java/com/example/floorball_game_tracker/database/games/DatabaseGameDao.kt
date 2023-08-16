package com.example.floorball_game_tracker.database.games

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
@Dao
interface DatabaseGameDao {
    @Insert
    suspend fun insert(game: DatabaseGame)

    /**
     * Upsert - wanneer we iets toevoegen met hetzelfde ID gaat het de game updaten/vervangen
     *  vararg is vergelijkbaar met het uitpakken van een array
     * insertAll(game1,game2,game3)
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg games: DatabaseGame)

    @Update
    suspend fun update(game: DatabaseGame)

    @Query("SELECT * FROM floorball_game_table WHERE game_id = :key")
    suspend fun get(key: Long): DatabaseGame?

    @Query("DELETE FROM floorball_game_table")
    suspend fun clear()

    /**
     * getAllGames als suspend functie (retourneert geen LiveData)
     *  moet naar de database en is een operatie dat tijd vraagt
     */
    @Query("SELECT * FROM floorball_game_table ORDER BY game_id DESC")
    suspend fun getAllGames(): List<DatabaseGame>

    /**
     * getAllGamesAsLiveData() niet als suspend functie (retourneert WEL LiveData)
     *  Als het LiveData retourneert hoeft het geen suspend functie te zijn
     *  Room gaat achter de schermen in zijn eigen IO thread de lijst bijhouden
     *  Wanneer de lijst volledig terug wordt opgehaald, dan wordt de LiveData variabele ge-update, en wordt de observer getriggered in de main thread
     */
    @Query("SELECT * FROM floorball_game_table ORDER BY game_id DESC")
    fun getAllGamesAsLiveData(): LiveData<List<DatabaseGame>>

    @Query("SELECT * FROM floorball_game_table ORDER BY game_id DESC LIMIT 1")
    suspend fun getLastGame(): DatabaseGame?

    // @Query("SELECT * FROM floorball_game_table WHERE  ")
    @Query("SELECT COUNT(*) FROM floorball_game_table")
    suspend fun numberOfGames(): Int
}
