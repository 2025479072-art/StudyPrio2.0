package com.example.studyprio

object InputValidator {
    const val DAYS_MESSAGE = "Days must be a whole number from 0 to 90"

    fun taskError(name: String): String? = when {
        name.isBlank() -> "Enter a task name."
        name.trim().length > 40 -> "Task name must be 40 characters or fewer."
        else -> null
    }

    fun daysError(text: String): String? {
        val days = text.trim().toIntOrNull() ?: return DAYS_MESSAGE
        return if (days in 0..90) null else DAYS_MESSAGE
    }
}

