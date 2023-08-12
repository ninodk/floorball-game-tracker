package com.example.floorball_game_tracker.database.games

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface DatabaseGameDao {
    @Insert
    suspend fun insert(game: DatabaseGame)

    @Update
    suspend fun update(game: DatabaseGame)

    @Query("SELECT * FROM floorball_game_table WHERE game_id = :key")
    suspend fun get(key: Long): DatabaseGame?

    @Query("DELETE FROM floorball_game_table")
    suspend fun clear()

    @Query("SELECT * FROM floorball_game_table ORDER BY game_id DESC")
    suspend fun getAllGames(): List<DatabaseGame>

    @Query("SELECT COUNT(*) FROM floorball_game_table")
    suspend fun numberOfGames(): Int
}
