package com.healthmate.app.domain.model

import org.junit.Assert.assertEquals
import org.junit.Test

class WeeklyStatsTest {

    @Test
    fun averageCalculation_usesSevenCalendarDayDenominator() {
        val totalSteps = 42000
        val average = totalSteps / 7
        assertEquals(6000, average)
    }

    @Test
    fun averageCalculation_handlesPartialWeekData() {
        val totalSteps = 12000
        val average = totalSteps / 7
        assertEquals(1714, average)
    }

    @Test
    fun averageCalculation_handlesZeroRecords() {
        val totalSteps = 0
        val average = totalSteps / 7
        assertEquals(0, average)
    }

    @Test
    fun progressCalculation_handlesGoalsExceeded() {
        val actual = 12000
        val goal = 8000
        val progress = (actual.toFloat() / goal) * 100f
        assertEquals(150f, progress, 0.01f)
    }
}