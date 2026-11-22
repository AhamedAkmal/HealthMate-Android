package com.healthmate.app.util

import org.junit.Assert.assertEquals
import org.junit.Test

class DateFormatterTest {

    @Test
    fun formatForDisplay_returnsCorrectFormat() {
        val isoDate = "2026-11-19"
        val expected = "Thursday, 19 November 2026"
        assertEquals(expected, DateFormatter.formatForDisplay(isoDate))
    }

    @Test
    fun formatForDisplay_handlesDifferentMonth() {
        val isoDate = "2026-01-05"
        val expected = "Monday, 5 January 2026"
        assertEquals(expected, DateFormatter.formatForDisplay(isoDate))
    }

    @Test
    fun formatForDisplay_handlesLeapYear() {
        val isoDate = "2028-02-29"
        val expected = "Tuesday, 29 February 2028"
        assertEquals(expected, DateFormatter.formatForDisplay(isoDate))
    }
}