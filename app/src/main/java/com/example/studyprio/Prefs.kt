package com.example.studyprio

import android.content.Context

data class SavedRecord(
    val task: String,
    val days: Int,
    val hours: Int,
    val difficulty: String,
    val level: String,
    val hoursPerDay: Double
)

object Prefs {
    private const val FILE = "studyprio_prefs"

    fun save(context: Context, r: SavedRecord) {
        context.getSharedPreferences(FILE, Context.MODE_PRIVATE).edit()
            .putBoolean("has_record", true)
            .putString("task", r.task)
            .putInt("days", r.days)
            .putInt("hours", r.hours)
            .putString("difficulty", r.difficulty)
            .putString("level", r.level)
            .putFloat("per_day", r.hoursPerDay.toFloat())
            .apply()
    }

    fun load(context: Context): SavedRecord? {
        val p = context.getSharedPreferences(FILE, Context.MODE_PRIVATE)
        if (!p.getBoolean("has_record", false)) return null
        return SavedRecord(
            task = p.getString("task", "") ?: "",
            days = p.getInt("days", 0),
            hours = p.getInt("hours", 0),
            difficulty = p.getString("difficulty", "") ?: "",
            level = p.getString("level", "") ?: "",
            hoursPerDay = p.getFloat("per_day", 0f).toDouble()
        )
    }
}

