package com.example.floorball_game_tracker.utils

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDateTime

class DateUtilsTest {
    @Test
    fun `parsing API date to local date`() {
        val dateTimeString = "2023-08-20T12:34:56+00:00"
        val expectedFormattedString = "Aug 20, 2023, 12:34 PM"

        val formattedString = parseAPIdates(dateTimeString)
        assertEquals(expectedFormattedString, formattedString)
    }

    @Test
    fun `parsing a Long to a date of type string`() {
        val milliseconds = 1692489600000L // Example timestamp
        val expectedFormattedString = "Aug 20, 2023, 02:00 AM"

        val formattedString = parseLongToDate(milliseconds)
        assertEquals(expectedFormattedString, formattedString)
    }

    @Test
    fun `Formatting a string to local date time`() {
        val dateTimeString = "Aug 20, 2023, 12:34 PM"
        val expectedLocalDateTime = LocalDateTime.of(2023, 8, 20, 12, 34)

        val localDateTime = formatStringToLocalDateTime(dateTimeString)
        assertEquals(expectedLocalDateTime, localDateTime)
    }
}
