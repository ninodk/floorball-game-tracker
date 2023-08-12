package com.example.floorball_game_tracker.models

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.example.floorball_game_tracker.testUtils.getOrAwaitValue
import com.example.floorball_game_tracker.screens.game.GameViewModel
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class GameViewModelTest {

    /**
     * InstantTastExecutor Rule is een Testwatcher die met de starting() functie een delegate gaat instantiëren die alle zaken in de huidge thread gaat uitvoeren
     *  Dit wordt onder andere gebruikt om LiveData succesvol te testen dat oorspronkelijk niet op de Main/UI thread draait
     *  Unit testen draaien wel op de main/ui thread
     */
    @get: Rule
    var instantExecutorRule = InstantTaskExecutorRule()

    @Test
    fun `initial score of home team and away team is 0` () {
        val viewModel = GameViewModel()
        assertEquals(0, viewModel.scoreHome.value)
        assertEquals(0, viewModel.scoreAway.value)
    }
    /**
     * De extensie functie getOrAwaitValue op LiveData in LiveDataTestUtil zet een observable ingang om onChange of transformations testen mogelijk te maken
     */
    @Test
    fun `initial value of home team and away team text is both 0` (){
        val viewModel = GameViewModel()
        val homeScoreText = viewModel.scoreHomeText.getOrAwaitValue()
        val awayScoreText = viewModel.scoreAwayText.getOrAwaitValue()
        assertEquals("0", homeScoreText)
        assertEquals("0", awayScoreText)
    }
}