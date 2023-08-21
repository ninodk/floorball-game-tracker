package com.example.floorball_game_tracker.screens.AddGame

import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import androidx.test.espresso.Espresso.onData
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.contrib.RecyclerViewActions.actionOnItemAtPosition
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withClassName
import androidx.test.espresso.matcher.ViewMatchers.withContentDescription
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import com.example.floorball_game_tracker.MainActivity
import com.example.floorball_game_tracker.R
import org.hamcrest.Description
import org.hamcrest.Matcher
import org.hamcrest.Matchers.allOf
import org.hamcrest.Matchers.anything
import org.hamcrest.Matchers.`is`
import org.hamcrest.TypeSafeMatcher
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@LargeTest
@RunWith(AndroidJUnit4::class)
class AddGameViewTest {

    @Rule
    @JvmField
    var mActivityScenarioRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun addGameViewTest() {
        val floatingActionButton = onView(
            allOf(
                withId(R.id.newGame_fab), withContentDescription("Add a Game"),
                childAtPosition(
                    allOf(
                        withId(R.id.homeConstraintLayout),
                        childAtPosition(
                            withId(R.id.homeCoordinator),
                            0
                        )
                    ),
                    4
                ),
                isDisplayed()
            )
        )
        floatingActionButton.perform(click())

        val appCompatEditText = onView(
            allOf(
                withId(R.id.inputHomeTeam),
                childAtPosition(
                    allOf(
                        withId(R.id.constraintLayoutAddGame),
                        childAtPosition(
                            withId(R.id.navHostFragment),
                            0
                        )
                    ),
                    1
                ),
                isDisplayed()
            )
        )
        appCompatEditText.perform(replaceText("Test"), closeSoftKeyboard())

        val appCompatEditText2 = onView(
            allOf(
                withId(R.id.inputAwayTeam),
                childAtPosition(
                    allOf(
                        withId(R.id.constraintLayoutAddGame),
                        childAtPosition(
                            withId(R.id.navHostFragment),
                            0
                        )
                    ),
                    2
                ),
                isDisplayed()
            )
        )
        appCompatEditText2.perform(replaceText("tester"), closeSoftKeyboard())

        val materialButton = onView(
            allOf(
                withId(R.id.pick_a_date_btn), withText("Pick a Date"),
                childAtPosition(
                    allOf(
                        withId(R.id.constraintLayoutAddGame),
                        childAtPosition(
                            withId(R.id.navHostFragment),
                            0
                        )
                    ),
                    5
                ),
                isDisplayed()
            )
        )
        materialButton.perform(click())

        val materialTextView = onData(anything())
            .inAdapterView(
                allOf(
                    withId(com.google.android.material.R.id.month_grid),
                    childAtPosition(
                        withClassName(`is`("android.widget.LinearLayout")),
                        1
                    )
                )
            )
            .atPosition(32)
        materialTextView.perform(click())

        val materialButton2 = onView(
            allOf(
                withId(com.google.android.material.R.id.month_navigation_next),
                withContentDescription("Change to next month"),
                childAtPosition(
                    allOf(
                        withId(com.google.android.material.R.id.month_navigation_bar),
                        childAtPosition(
                            withClassName(`is`("android.widget.LinearLayout")),
                            0
                        )
                    ),
                    2
                ),
                isDisplayed()
            )
        )
        materialButton2.perform(click())

        val materialButton3 = onView(
            allOf(
                withId(com.google.android.material.R.id.month_navigation_fragment_toggle),
                withText("September 2023"),
                childAtPosition(
                    childAtPosition(
                        withId(com.google.android.material.R.id.month_navigation_bar),
                        0
                    ),
                    0
                ),
                isDisplayed()
            )
        )
        materialButton3.perform(click())

        val recyclerView = onView(
            allOf(
                withId(com.google.android.material.R.id.mtrl_calendar_year_selector_frame),
                childAtPosition(
                    withId(com.google.android.material.R.id.mtrl_calendar_selection_frame),
                    0
                )
            )
        )
        recyclerView.perform(actionOnItemAtPosition<ViewHolder>(124, click()))

        val materialTextView2 = onData(anything())
            .inAdapterView(
                allOf(
                    withId(com.google.android.material.R.id.month_grid),
                    childAtPosition(
                        withClassName(`is`("android.widget.LinearLayout")),
                        1
                    )
                )
            )
            .atPosition(26)
        materialTextView2.perform(click())

        val materialButton4 = onView(
            allOf(
                withId(com.google.android.material.R.id.confirm_button), withText("OK"),
                childAtPosition(
                    allOf(
                        withId(com.google.android.material.R.id.date_picker_actions),
                        childAtPosition(
                            withId(com.google.android.material.R.id.mtrl_calendar_main_pane),
                            1
                        )
                    ),
                    1
                ),
                isDisplayed()
            )
        )
        materialButton4.perform(click())

        val materialButton5 = onView(
            allOf(
                withId(R.id.saveNewGame_btn), withText("Save"),
                childAtPosition(
                    allOf(
                        withId(R.id.constraintLayoutAddGame),
                        childAtPosition(
                            withId(R.id.navHostFragment),
                            0
                        )
                    ),
                    4
                ),
                isDisplayed()
            )
        )
        materialButton5.perform(click())
    }

    private fun childAtPosition(
        parentMatcher: Matcher<View>,
        position: Int
    ): Matcher<View> {

        return object : TypeSafeMatcher<View>() {
            override fun describeTo(description: Description) {
                description.appendText("Child at position $position in parent ")
                parentMatcher.describeTo(description)
            }

            public override fun matchesSafely(view: View): Boolean {
                val parent = view.parent
                return parent is ViewGroup && parentMatcher.matches(parent) &&
                    view == parent.getChildAt(position)
            }
        }
    }
}
