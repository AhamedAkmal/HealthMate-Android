package com.healthmate.app.presentation.addrecord

import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class AddRecordValidatorTest {

    @Test
    fun validate_emptySteps_returnsError() {
        val state = AddRecordUiState(
            date = LocalDate.now(),
            steps = "",
            calories = "100",
            water = "500"
        )
        val result = AddRecordValidator.validate(state)
        assertNotNull(result.stepsError)
    }

    @Test
    fun validate_negativeCalories_returnsError() {
        val state = AddRecordUiState(
            date = LocalDate.now(),
            steps = "1000",
            calories = "-50",
            water = "500"
        )
        val result = AddRecordValidator.validate(state)
        assertNotNull(result.caloriesError)
    }

    @Test
    fun validate_futureDate_returnsError() {
        val state = AddRecordUiState(
            date = LocalDate.now().plusDays(1),
            steps = "1000",
            calories = "100",
            water = "500"
        )
        val result = AddRecordValidator.validate(state)
        assertNotNull(result.dateError)
    }

    @Test
    fun validate_allFieldsValid_returnsNoErrors() {
        val state = AddRecordUiState(
            date = LocalDate.now(),
            steps = "5000",
            calories = "200",
            water = "1500"
        )
        val result = AddRecordValidator.validate(state)
        assertNull(result.stepsError)
        assertNull(result.caloriesError)
        assertNull(result.waterError)
        assertNull(result.dateError)
        assertTrue(AddRecordValidator.isValid(result))
    }

    @Test
    fun validate_emptyForm_isNotValid() {
        val state = AddRecordUiState(
            date = LocalDate.now(),
            steps = "",
            calories = "",
            water = ""
        )
        val result = AddRecordValidator.validate(state)
        assertFalse(AddRecordValidator.isValid(result))
    }
}