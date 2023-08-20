package com.example.floorball_game_tracker.screens.home

import android.app.Application
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Transformations
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.floorball_game_tracker.database.FloorballDatabase
import com.example.floorball_game_tracker.domain.Game
import com.example.floorball_game_tracker.repository.GameRepository
import com.example.floorball_game_tracker.screens.utils.GameApiStatus
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import timber.log.Timber

@RequiresApi(Build.VERSION_CODES.O)
class GameOverviewViewModel(application: Application) : ViewModel() {
    private val database = FloorballDatabase.getInstance(application.applicationContext)
    private val gameRepository = GameRepository(database)

    /**
     * Transformation Map vs Switch Map
     *      Transformation Map
     *          omzetten van LiveData naar andere LiveData (om de content van de LiveData te veranderen)
     *      Switch Map
     *          Switch map gaat een functie uivoeren wanneer LiveData verandert
     */
    private val _filter = MutableLiveData<String?>(null)
    val games = Transformations.switchMap(_filter) {
        when (it) {
            "Today" -> gameRepository.getGamesForToday()
            "Tomorrow" -> gameRepository.getGamesForTomorrow()
            else -> gameRepository.games
        }
    }
    fun filterChip(tag: String, checked: Boolean) {
        _filter.value = if (checked) tag else null
    }

    private val _status = MutableLiveData<GameApiStatus>()
    val status: LiveData<GameApiStatus>
        get() = _status

    private val _navigateSelectedGame = MutableLiveData<Game?>()
    val navigateSelectedGame: LiveData<Game?>
        get() = _navigateSelectedGame

    init {
        /**
         * Hier mogen geen suspend functies aangeroepen worden
         */
        // getGameFromApi()
        initializeData()
    }

    /*
    private fun getGameFromApi() {
        viewModelScope.launch {
            var getGamesDeferred = GameApiService.INSTANCE.getGames()

            try {
                _status.value = GameApiStatus.LOADING
                var result = getGamesDeferred.await()
                _status.value = GameApiStatus.DONE
                Timber.i("${result.response[0]}")
                _gamesFromAPI.value = listOf(result.response[0])

            } catch (e: Exception) {
                _status.value = GameApiStatus.ERROR
                _gamesFromAPI.value = listOf()
            }
        }
    }
 */
    private fun initializeData() {
        viewModelScope.launch {
            _status.value = GameApiStatus.LOADING
            try {
                gameRepository.refreshGames()
                _status.value = GameApiStatus.DONE
            } catch (e: Exception) {
                _status.value = GameApiStatus.ERROR
            }
        }
    }
    fun displaySelectedGame(game: Game) {
        _navigateSelectedGame.value = game
    }
    fun displaySelectedGameComplete() {
        _navigateSelectedGame.value = null
    }

    override fun onCleared() {
        super.onCleared()
        Timber.i("Game overview model destroyed")
        viewModelScope.cancel()
    }
}
