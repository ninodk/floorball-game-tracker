package com.example.floorball_game_tracker.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.floorball_game_tracker.database.games.DatabaseGame
import com.example.floorball_game_tracker.database.games.DatabaseGameDao

@Database(entities = [DatabaseGame::class], version = 1, exportSchema = false)
abstract class FloorballDatabase : RoomDatabase() {
    abstract val databaseGameDao: DatabaseGameDao

    companion object {
        @Volatile
        private var INSTANCE: FloorballDatabase? = null

        /**
         * Double Checked Locking Pattern
         *
         */
        fun getInstance(context: Context): FloorballDatabase {
            var instance = INSTANCE

            if (instance != null) {
                return instance
            }
            // Hier komen ontelbaar veel threads toe, die een voor een in het synchronized block toegang krijgen
            synchronized(this) {
                if (instance == null) {
                    instance = Room.databaseBuilder(
                        context.applicationContext,
                        FloorballDatabase::class.java,
                        "floorball_database"
                    )
                        .fallbackToDestructiveMigration()
                        .build()
                    INSTANCE = instance
                }
                return instance!!
            }
        }
    }
}
