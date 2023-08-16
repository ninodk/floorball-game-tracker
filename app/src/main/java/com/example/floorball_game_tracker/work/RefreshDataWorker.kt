package com.example.floorball_game_tracker.work

import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.floorball_game_tracker.database.FloorballDatabase
import com.example.floorball_game_tracker.database.FloorballDatabase.Companion.getInstance
import com.example.floorball_game_tracker.repository.GameRepository
import retrofit2.HttpException

/**
 * Implements CoroutineWorker to support Coroutines
 */
class RefreshDataWorker(appContext: Context, params: WorkerParameters) : CoroutineWorker(appContext, params) {
    companion object {
        const val WORK_NAME = "RefreshDataWorker"
    }
    /**
     * doWork() is de coroutine versie van de suspend functie
     *      Worker blijft runnen totdat doWork een resultaat heeft
     *      Draait in achtergrond thread
     */
    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun doWork(): Result {
        val database = FloorballDatabase.getInstance(applicationContext)
        val repository = GameRepository(database)

        return try {
            repository.refreshGames()
            Result.success()
        } catch (e: HttpException) { // HttpException van retrofit
            Result.retry() // Probeer nog eens ergen in de toekomst opnieuw
        }
    }
}
