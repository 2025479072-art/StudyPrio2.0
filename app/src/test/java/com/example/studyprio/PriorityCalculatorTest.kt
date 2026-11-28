package com.example.studyprio

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PriorityCalculatorTest {
    private fun check(days: Int, hours: Int, d: Difficulty, level: String, perDay: Double, risk: Boolean) {
        val r = PriorityCalculator.calculate(days, hours, d)
        assertEquals(level, r.level)
        assertEquals(perDay, r.hoursPerDay, 0.001)
        assertEquals(risk, r.atRisk)
    }

    // Normal
    @Test fun n1_medium() = check(5, 10, Difficulty.MEDIUM, "Medium", 2.5, false)
    @Test fun n2_low() = check(10, 6, Difficulty.EASY, "Low", 0.6, false)
    @Test fun n3_high() = check(3, 6, Difficulty.MEDIUM, "High", 2.5, false)
    @Test fun n4_heavyRaisesLevel() = check(6, 12, Difficulty.HARD, "High", 3.0, false)

    // Boundary
    @Test fun b1_sixHoursNoRisk() = check(2, 8, Difficulty.HARD, "Urgent", 6.0, false)
    @Test fun b2_zeroDaysAtRisk() = check(0, 7, Difficulty.EASY, "Urgent", 7.0, true)

    // Invalid
    @Test fun i1_negativeDays() {
        assertEquals(InputValidator.DAYS_MESSAGE, InputValidator.daysError("-2"))
    }
    @Test fun i2_blankTaskName() {
        assertNotNull(InputValidator.taskError("   "))
    }
}

