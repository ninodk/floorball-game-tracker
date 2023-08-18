package com.example.floorball_game_tracker.screens.game

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.floorball_game_tracker.domain.Game
import com.example.floorball_game_tracker.testUtils.getOrAwaitValue
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

@Config(sdk = [30]) // Remove when Robolectric supports SDK 31
@RunWith(AndroidJUnit4::class)
class GameViewModelTest {

    val game = Game(0L, "Juventus Floorball Club", "", "TMD Aalst", "", 0, 0, "1692230400000")
    /**
     * InstantTastExecutor Rule is een Testwatcher die met de starting() functie een delegate gaat instantiëren die alle zaken in de huidge thread gaat uitvoeren
     *  Dit wordt onder andere gebruikt om LiveData succesvol te testen dat oorspronkelijk niet op de Main/UI thread draait
     *  Unit testen draaien wel op de main/ui thread
     */
    @get: Rule
    var instantExecutorRule = InstantTaskExecutorRule()

    @Test
    fun `initial score of home team and away team is 0`() {
        val viewModel = GameViewModel(game, ApplicationProvider.getApplicationContext())
        assertEquals(0, viewModel.scoreHome.value)
        assertEquals(0, viewModel.scoreAway.value)
    }
    /**
     * De extensie functie getOrAwaitValue op LiveData in LiveDataTestUtil zet een observable ingang om onChange of transformations testen mogelijk te maken
     */
    @Test
    fun `initial value of home team and away team text is both 0`() {
        val viewModel = GameViewModel(game, ApplicationProvider.getApplicationContext())
        val homeScoreText = viewModel.scoreHomeText.getOrAwaitValue()
        val awayScoreText = viewModel.scoreAwayText.getOrAwaitValue()
        assertEquals("0", homeScoreText)
        assertEquals("0", awayScoreText)
    }
}
