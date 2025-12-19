package com.example.balanceme.utils

import java.sql.Timestamp
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object Calculations {


    fun calTimeBetweenDates(startDate: String): String {
        val fullFmt = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        val dateOnlyFmt = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

        // Convert "now" to the same full format
        val nowMillis = System.currentTimeMillis()
        val endDate = fullFmt.format(Date(nowMillis))

        val date1 = try {
            fullFmt.parse(startDate)
        } catch (_: ParseException) {
            // try date-only by appending midnight
            dateOnlyFmt.parse(startDate)?.let { d ->
                fullFmt.parse("${dateOnlyFmt.format(d)} 00:00")
            }
        } ?: return "" // bail out safely if still bad

        val date2 = fullFmt.parse(endDate) ?: return ""

        var diff = date2.time - date1.time
        val isNegative = diff < 0
        if (isNegative) diff = -diff

        val minutes = diff / (60 * 1000)
        val hours = diff / (60 * 60 * 1000)
        val days = diff / (24 * 60 * 60 * 1000)
        val months = days / 30
        val years = days / 365

        return if (isNegative) {
            when {
                minutes < 240 -> "Starts in $minutes minutes"
                hours   < 48  -> "Starts in $hours hours"
                days    < 61  -> "Starts in $days days"
                months  < 240 -> "Starts in $months months"
                else          -> "Starts in $years years"
            }
        } else {
            when {
                minutes < 240 -> "$minutes minutes ago"
                hours   < 48  -> "$hours hours ago"
                days    < 61  -> "$days days ago"
                months  < 240 -> "$months months ago"
                else          -> "$years years ago"
            }
        }
    }


    private fun timeStampToString(timeStamp: Long): String {
        val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        return sdf.format(Date(timeStamp))
    }

    // DatePicker gives month as 0..11 → always add 1
    fun cleanDate(_day: Int, _monthZeroBased: Int, _year: Int): String {
        val day = if (_day < 10) "0$_day" else "$_day"
        val monthOneBased = _monthZeroBased + 1
        val month = if (monthOneBased < 10) "0$monthOneBased" else "$monthOneBased"
        return "$day/$month/$_year"
    }

    fun cleanTime(_hour: Int, _min: Int): String {
        val hour = if (_hour < 10) "0$_hour" else "$_hour"
        val min  = if (_min  < 10) "0$_min"  else "$_min"
        return "$hour:$min"
    }
}
