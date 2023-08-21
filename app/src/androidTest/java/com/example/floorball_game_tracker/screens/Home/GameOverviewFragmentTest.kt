package com.example.floorball_game_tracker.screens.Home

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.testing.launchFragmentInContainer
import androidx.navigation.NavController
import androidx.navigation.Navigation
import androidx.recyclerview.widget.RecyclerView
import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.Espresso
import androidx.test.espresso.action.ViewActions
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.matcher.ViewMatchers
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.MediumTest
import com.example.floorball_game_tracker.data.source.FakeGameRepository
import com.example.floorball_game_tracker.repository.IGameRepository
import com.example.floorball_game_tracker.screens.home.HomeFragment

import org.junit.Before
import org.junit.Test

import com.example.floorball_game_tracker.R
import com.example.floorball_game_tracker.domain.Game
import com.example.floorball_game_tracker.screens.home.HomeFragmentDirections
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.runBlocking
import org.junit.runner.RunWith
import org.mockito.Mockito

@RunWith(AndroidJUnit4::class)
@MediumTest
@ExperimentalCoroutinesApi
class GameOverviewFragmentTest {
    private lateinit var repository: IGameRepository

    @Before
    fun initRepository() {
        repository = FakeGameRepository()
    }


    @Test
    fun clickAddTaskButton_navigateToAddGameFragment() {
        // Starting from the Home fragment
        val scenario = launchFragmentInContainer<HomeFragment>(
            Bundle(),
            R.style.Theme_Floorballgametracker_New
        )
        val navController = Mockito.mock(NavController::class.java)
        scenario.onFragment {
            Navigation.setViewNavController(it.view!!, navController)
        }

        // When we click on the FAB add button
        Espresso.onView(withId(R.id.newGame_fab)).perform(ViewActions.click())

        // Then verify that we navigate to the add screen
        Mockito.verify(navController).navigate(
            HomeFragmentDirections.actionHomeFragmentToAddGameFragment()
        )
    }
}