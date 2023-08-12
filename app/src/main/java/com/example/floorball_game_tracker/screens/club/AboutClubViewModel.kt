package com.example.floorball_game_tracker.screens.club

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class AboutClubViewModel : ViewModel() {

    private val _saveEvent = MutableLiveData<Boolean>()
    val saveEvent: LiveData<Boolean>
        get() = saveEvent

    private val _clubName = MutableLiveData<String>()
    val clubName: LiveData<String>
        get() = clubName

    init {
        _saveEvent.value = false
    }

    fun saveClubNameClick() {
        _saveEvent.value = true
    }
    fun saveEventDone() {
        _saveEvent.value = false
    }

    fun saveClub(newClubName: String) {
        _clubName.value = newClubName
    }
}
