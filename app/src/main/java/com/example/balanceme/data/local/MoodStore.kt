package com.example.balanceme.data.local



import android.content.Context
import android.util.Log
import org.json.JSONArray
import org.json.JSONObject

private const val PREF = "mood_prefs"
private const val KEY = "mood_list"

object MoodStore {
    fun getAll(ctx: Context): List<com.example.balanceme.data.models.MoodEntry> {
        val arr = JSONArray(ctx.getSharedPreferences(PREF, 0).getString(KEY, "[]"))
        val out = mutableListOf<com.example.balanceme.data.models.MoodEntry>()
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            out += com.example.balanceme.data.models.MoodEntry(
                o.getLong("time"), o.getString("emoji"), o.optString("note","")
            )
        }
        return out.sortedByDescending { it.time }
    }

    fun add(ctx: Context, entry: com.example.balanceme.data.models.MoodEntry) {
        val sp = ctx.getSharedPreferences(PREF, 0)
        val arr = JSONArray(sp.getString(KEY, "[]"))
        val obj = JSONObject().apply {
            put("time", entry.time); put("emoji", entry.emoji); put("note", entry.note)
        }
        arr.put(obj)
        sp.edit().putString(KEY, arr.toString()).apply()
    }
}
