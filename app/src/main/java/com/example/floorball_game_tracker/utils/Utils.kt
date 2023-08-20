package com.example.floorball_game_tracker.utils

import android.os.Build
import androidx.annotation.RequiresApi
import java.text.SimpleDateFormat
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Date
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
fun parseAPIdate(dateTimeString: String): String {
    val localDateTime = LocalDateTime.parse(dateTimeString, DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss+00:00"))
    val formatter = DateTimeFormatter.ofPattern("MMM d, yyyy, hh:mm a").withLocale(Locale.US)
    return localDateTime.format(formatter)
}
@RequiresApi(Build.VERSION_CODES.O)
fun parseLongToDate(milliseconds: Long): String {
    val dateFormat = SimpleDateFormat("MMM d, yyyy, hh:mm a", Locale.US)
    val dateTime = Date(milliseconds)
    return dateFormat.format(dateTime)
}
@RequiresApi(Build.VERSION_CODES.O)
fun formatStringToLocalDateTime(dateTime: String): LocalDateTime {
    val formatter = DateTimeFormatter.ofPattern("MMM d, yyyy, hh:mm a").withLocale(Locale.US)
    return LocalDateTime.parse(dateTime, formatter)
}
@RequiresApi(Build.VERSION_CODES.O)
fun getDateOfTodayString(): String {
    val localDateTime = LocalDateTime.now()
    val formatter = DateTimeFormatter.ofPattern("MMM d, yyyy, hh:mm a").withLocale(Locale.US)
    return localDateTime.format(formatter)
}
@RequiresApi(Build.VERSION_CODES.O)
fun getDateOfTomorrowString(): String {
    val localDateTime = LocalDateTime.now().plusDays(1)
    val formatter = DateTimeFormatter.ofPattern("MMM d, yyyy, h:mm a").withLocale(Locale.US)
    return localDateTime.format(formatter)
}