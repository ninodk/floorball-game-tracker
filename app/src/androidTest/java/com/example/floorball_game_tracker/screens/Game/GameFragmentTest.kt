package com.example.floorball_game_tracker.screens.Game

import android.os.Bundle
import android.os.Parcelable
import androidx.fragment.app.testing.launchFragmentInContainer
import androidx.navigation.NavController
import androidx.navigation.Navigation
import androidx.test.espresso.Espresso
import androidx.test.espresso.assertion.ViewAssertions
import androidx.test.espresso.matcher.ViewMatchers
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.MediumTest
import com.example.floorball_game_tracker.data.source.FakeGameRepository
import com.example.floorball_game_tracker.domain.Game
import com.example.floorball_game_tracker.repository.GameRepository
import com.example.floorball_game_tracker.repository.IGameRepository
import com.example.floorball_game_tracker.screens.game.GameFragment
import com.example.floorball_game_tracker.screens.game.GameFragmentArgs
import kotlinx.coroutines.runBlocking
import org.junit.Before
import org.junit.Test
import com.example.floorball_game_tracker.R
import com.example.floorball_game_tracker.screens.home.HomeFragmentDirections
import kotlinx.coroutines.ExperimentalCoroutinesApi
import org.junit.runner.RunWith

import org.mockito.Mockito.mock
import org.mockito.Mockito.verify

/**
 * Integration test for the Game (details) screen.
 */
@MediumTest
@RunWith(AndroidJUnit4::class)
@ExperimentalCoroutinesApi
class GameFragmentTest {
    private lateinit var repository: IGameRepository

    @Before
    fun initRepository() {
        repository = FakeGameRepository()
    }

    @Test
    fun activeGameDetails_DisplayedInUi(): Unit = runBlocking {
        // Adding a game to the "DB" with our "repository"
        val activeGame =
            Game(0L, "Juventus Floorball Club", "", "TMD Aalst", "", 0, 0, "1692230400000")
        repository.saveGameToDatabase(activeGame)

        val bundle = Bundle()
        bundle.putParcelable("selectedGame", activeGame)
        GameFragment().arguments = bundle
        launchFragmentInContainer<GameFragment>(bundle, R.style.Theme_Floorballgametracker_New)


        // Then making sure our game details are displayed on our screen
        Espresso.onView(withId(R.id.homeTitle_txt))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
        Espresso.onView(withId(R.id.awayTitle_txt))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
        Espresso.onView(withId(R.id.homeTeam_image))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
        Espresso.onView(withId(R.id.awayTeam_image))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
        Espresso.onView(withId(R.id.homeTeam_txt))
            .check(ViewAssertions.matches(ViewMatchers.withText("Juventus Floorball Club")))
        Espresso.onView(withId(R.id.awayTeam_txt))
            .check(ViewAssertions.matches(ViewMatchers.withText("TMD Aalst")))
        Espresso.onView(withId(R.id.scoreHome_txt))
            .check(ViewAssertions.matches(ViewMatchers.withText("0")))
        Espresso.onView(withId(R.id.scoreAway_txt))
            .check(ViewAssertions.matches(ViewMatchers.withText("0")))
        Espresso.onView(withId(R.id.startGame_btn))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
        Espresso.onView(withId(R.id.endGame_btn))
            .check(ViewAssertions.matches(ViewMatchers.isNotEnabled()))
        Espresso.onView(withId(R.id.pauzeGame_btn))
            .check(ViewAssertions.matches(ViewMatchers.isNotEnabled()))
        Espresso.onView(withId(R.id.goalHome_btn))
            .check(ViewAssertions.matches(ViewMatchers.isNotEnabled()))
        Espresso.onView(withId(R.id.goalAway_btn))
            .check(ViewAssertions.matches(ViewMatchers.isNotEnabled()))
    }
}