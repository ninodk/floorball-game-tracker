package com.example.floorball_game_tracker

import androidx.test.espresso.Espresso
import androidx.test.espresso.assertion.ViewAssertions
import androidx.test.espresso.matcher.ViewMatchers
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.hamcrest.core.AllOf
import org.hamcrest.core.Is
import org.junit.Rule

import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class GameOverviewTest {

    val main: MainActivity = MainActivity()

    @Test
    fun overviewGames() {
        val recyclerView = Espresso.onView(
            AllOf.allOf(
                withId(R.id.gamesList),
                ViewMatchers.withChild(
                    ViewMatchers.withClassName(Is.`is`("androidx.constraintlayout.widget.ConstraintLayout"))
                )
            )
        )

        val textView = Espresso.onView(
            AllOf.allOf(
                withId(R.id.gamesTitle_text),
                ViewMatchers.withText("Games (0)"),
                ViewMatchers.withParent(ViewMatchers.withParent(withId(R.id.navHostFragment))),
                ViewMatchers.isDisplayed()
            )
        )
        textView.check(ViewAssertions.matches(ViewMatchers.withText("Games (0)")))
    }
}