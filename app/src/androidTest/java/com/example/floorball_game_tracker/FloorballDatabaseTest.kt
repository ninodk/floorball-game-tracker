package com.example.floorball_game_tracker

import android.util.Log
import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.example.floorball_game_tracker.database.FloorballDatabase
import com.example.floorball_game_tracker.database.games.DatabaseGameDao
import com.example.floorball_game_tracker.domain.Game
import com.example.floorball_game_tracker.domain.asDatabaseModel
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.IOException

@RunWith(AndroidJUnit4::class)
class FloorballDatabaseTest {
    private lateinit var databaseGameDao: DatabaseGameDao
    private lateinit var db: FloorballDatabase

    @Before
    fun createDb() {
        Log.i("before", "running before")
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        // Using an in-memory database because the information stored here disappears when the
        // process is killed.
        db = Room.inMemoryDatabaseBuilder(context, FloorballDatabase::class.java)
            // Allowing main thread queries, just for testing.
            .allowMainThreadQueries()
            .build()
        databaseGameDao = db.databaseGameDao
    }

    @After
    @Throws(IOException::class)
    fun closeDb() {
        db.close()
    }

    @Test
    @Throws(Exception::class)
    fun insertAndGetGame() = runBlocking {
        val game = Game(0L, "Juventus Floorball Club", "", "TMD Aalst", "", 0, 0, "1692230400000")
        databaseGameDao.insert(game.asDatabaseModel())
        val lastGame = databaseGameDao.getLastGame()
        Assert.assertEquals(lastGame?.homeTeam, "Juventus Floorball Club")
        val nrGames = databaseGameDao.numberOfGames()
        Assert.assertEquals(nrGames!!, 1)
    }

    @Test
    @Throws(Exception::class)
    fun alterHomeScore() = runBlocking {
        val game = Game(0L, "Juventus Floorball Club", "", "TMD Aalst", "", 7, 0, "1692230400000")
        databaseGameDao.insert(game.asDatabaseModel())
        game!!.scoreHome = 10
        databaseGameDao.update(game!!.asDatabaseModel())
        Assert.assertEquals(game?.scoreHome, 10)
    }
}
