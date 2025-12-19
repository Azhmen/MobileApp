package com.example.balanceme.data.local

import android.content.Context

object HydrationPrefs {
    private const val PREF = "hydration_prefs"
    private const val KEY_MIN = "interval_min"
    fun setIntervalMinutes(ctx: Context, minutes: Int) =
        ctx.getSharedPreferences(PREF, 0).edit().putInt(KEY_MIN, minutes).apply()

    fun getIntervalMinutes(ctx: Context) =
        ctx.getSharedPreferences(PREF, 0).getInt(KEY_MIN, 0)
}
