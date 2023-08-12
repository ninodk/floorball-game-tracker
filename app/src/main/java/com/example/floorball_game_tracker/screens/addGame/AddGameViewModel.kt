package com.example.floorball_game_tracker.screens.addGame

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.floorball_game_tracker.database.games.DatabaseGameDao

class AddGameViewModel(val database: DatabaseGameDao, application: Application) : AndroidViewModel(application)
