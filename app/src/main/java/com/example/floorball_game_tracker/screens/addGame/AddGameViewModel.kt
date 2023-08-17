package com.example.floorball_game_tracker.screens.addGame

import android.app.Application
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.floorball_game_tracker.R
import com.example.floorball_game_tracker.database.FloorballDatabase
import com.example.floorball_game_tracker.domain.Game
import com.example.floorball_game_tracker.repository.GameRepository
import com.example.floorball_game_tracker.utils.Event
import com.example.floorball_game_tracker.utils.formatDateTimeToLocal
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@RequiresApi(Build.VERSION_CODES.O)
class AddGameViewModel(application: Application) : AndroidViewModel(application) {

    private val database = FloorballDatabase.getInstance(application.applicationContext)
    private val gameRepository = GameRepository(database)

//    val homeTeam = MutableLiveData<String>()
//    val awayTeam = MutableLiveData<String>()


    private val _parsedDate = MutableLiveData<String>()
    val parsedDate: LiveData<String>
        get() = _parsedDate

    private val _saveEventClicked = MutableLiveData<Boolean>()
    val saveEventClicked: LiveData<Boolean>
        get() = _saveEventClicked

    private val _saveEventDone = MutableLiveData<Boolean>()
    val saveEventDone: LiveData<Boolean>
        get() = _saveEventDone

    private val _chooseDateEvent = MutableLiveData<Boolean>()
    val chooseDateEvent: LiveData<Boolean>
        get() = _chooseDateEvent

    private val _snackbarText = MutableLiveData<Event<Int>>()
    val snackbarText: LiveData<Event<Int>> = _snackbarText

    init {
        _saveEventClicked.value = false
        _saveEventDone.value = false
        _chooseDateEvent.value = false
    }

    fun saveGameClick() {
        _saveEventClicked.value = true
    }

    fun saveEventDone() {
        _saveEventClicked.value = false
        _saveEventDone.value = true
    }

    fun chooseDateClick() {
        _chooseDateEvent.value = true
    }

    fun chooseDateDone() {
        _chooseDateEvent.value = false
    }

    fun datePicked(date: Long) {
        _parsedDate.value = formatDateTimeToLocal(date)
    }

    fun saveGame(homeTeam: String, awayTeam: String) {
        val parsedData = parsedDate.value
        if (homeTeam.isEmpty() || awayTeam.isEmpty() || parsedData == null) {
            _snackbarText.value = Event(R.string.empty_create_game_fields)
            return
        }
        viewModelScope.launch {
            createGame(Game(0L, homeTeam, "", awayTeam, "", 0, 0, parsedData))
            saveEventDone()
        }
    }

    private suspend fun createGame(game: Game) {
        gameRepository.saveGameToDatabase(game)
    }
}
