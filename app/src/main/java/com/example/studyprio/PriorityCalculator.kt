package com.example.studyprio

enum class Difficulty(val factor: Double, val label: String) {
    EASY(1.0, "Easy"),
    MEDIUM(1.25, "Medium"),
    HARD(1.5, "Hard")
}

data class PlanResult(
    val level: String,
    val hoursPerDay: Double,
    val advice: String,
    val atRisk: Boolean
)

object PriorityCalculator {
    private val levels = listOf("Low", "Medium", "High", "Urgent")

    fun calculate(days: Int, hours: Int, difficulty: Difficulty): PlanResult {
        // Rule 1: workload per day (0 days counts as 1)
        val perDay = hours * difficulty.factor / maxOf(days, 1)

        // Rule 2: priority by days left, raised one level for heavy workload
        var index = when {
            days <= 1 -> 3
            days <= 3 -> 2
            days <= 7 -> 1
            else -> 0
        }
        if (perDay >= 3.0) index = minOf(index + 1, 3)

        // Rule 3: risk check
        val atRisk = perDay > 6.0

        val base = when (levels[index]) {
            "Urgent" -> "Start today and split into 2-hour sessions."
            "High" -> "Start within a day and work in focused 2-hour sessions."
            "Medium" -> "Plan fixed study slots during this week."
            else -> "Schedule it early and check your progress weekly."
        }
        val advice = if (atRisk) "$base At risk: reduce the scope or ask for more time." else base

        return PlanResult(levels[index], Math.round(perDay * 10) / 10.0, advice, atRisk)
    }
}