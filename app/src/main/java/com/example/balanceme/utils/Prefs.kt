package com.example.balanceme.utils


import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class Prefs(ctx: Context) {
    private val sp = ctx.getSharedPreferences("wellness_prefs", Context.MODE_PRIVATE)
    private val gson = Gson()

    // ---- Mood data model stored as JSON (no DB) ----
    data class MoodEntry(
        val id: Long = System.currentTimeMillis(),
        val timestamp: Long = System.currentTimeMillis(),
        val emoji: String,       // e.g. "🙂"
        val note: String = ""    // optional
    )

    fun getMoods(): MutableList<MoodEntry> {
        val json = sp.getString("moods_json", "[]")
        val type = object : TypeToken<MutableList<MoodEntry>>() {}.type
        return gson.fromJson(json, type)
    }

    fun saveMoods(list: List<MoodEntry>) {
        sp.edit().putString("moods_json", gson.toJson(list)).apply()
    }

    // ---- Hydration settings (booleans/ints) ----
    fun setHydrationEnabled(b: Boolean) = sp.edit().putBoolean("hydration_enabled", b).apply()
    fun isHydrationEnabled(): Boolean = sp.getBoolean("hydration_enabled", false)

    fun setHydrationIntervalMins(mins: Int) = sp.edit().putInt("hydration_interval_mins", mins).apply()
    fun getHydrationIntervalMins(): Int = sp.getInt("hydration_interval_mins", 120)
    // Add these methods to your existing Prefs class
    fun setStars(stars: Int) = sp.edit().putInt("total_stars", stars).apply()
    fun getStars(): Int = sp.getInt("total_stars", 0)
}
