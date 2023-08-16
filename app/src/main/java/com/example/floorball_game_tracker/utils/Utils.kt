package com.example.floorball_game_tracker.utils

import android.os.Build
import androidx.annotation.RequiresApi
import java.text.SimpleDateFormat
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Date
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
fun formatDateTimeFromISO(dateTimeString: String): String {
    val localDateTime = LocalDateTime.parse(dateTimeString, DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss+00:00"))
    val formatter = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM)
    return localDateTime.format(formatter)
}
@RequiresApi(Build.VERSION_CODES.O)
fun formatDateTimeToLocal(milliseconds: Long): String {
    val dateFormat = SimpleDateFormat("MMM d, yyyy, h:mm:ss a", Locale.US)
    val dateTime = Date(milliseconds)
    return dateFormat.format(dateTime)
}
