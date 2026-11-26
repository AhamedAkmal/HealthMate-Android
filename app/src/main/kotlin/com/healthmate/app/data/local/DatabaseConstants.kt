package com.healthmate.app.data.local

import java.time.LocalDate

object DatabaseConstants {
    // Database Info
    const val DATABASE_NAME = "healthmate.db"
    const val DATABASE_VERSION = 1

    // Table Info
    const val TABLE_HEALTH_RECORDS = "health_records"

    // Columns
    const val COLUMN_ID = "id"
    const val COLUMN_DATE = "date"
    const val COLUMN_STEPS = "steps"
    const val COLUMN_CALORIES = "calories"
    const val COLUMN_WATER = "water"

    // SQL Statements
    const val SQL_CREATE_HEALTH_RECORDS_TABLE = """
        CREATE TABLE $TABLE_HEALTH_RECORDS (
            $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
            $COLUMN_DATE TEXT NOT NULL UNIQUE,
            $COLUMN_STEPS INTEGER NOT NULL CHECK($COLUMN_STEPS >= 0),
            $COLUMN_CALORIES INTEGER NOT NULL CHECK($COLUMN_CALORIES >= 0),
            $COLUMN_WATER INTEGER NOT NULL CHECK($COLUMN_WATER >= 0)
        )
    """

    const val SQL_DROP_HEALTH_RECORDS_TABLE = "DROP TABLE IF EXISTS $TABLE_HEALTH_RECORDS"

    // Initial Dummy Data (5 records)
    // Initial Dummy Data (5 records)
    data class DummyRecord(
        val date: String,
        val steps: Int,
        val calories: Int,
        val water: Int
    )

    // Dynamic dates: ensures the records fall within the current 7-day window.
    // Note: Does NOT include today, so the Dashboard starts empty.
    val INITIAL_DUMMY_DATA: List<DummyRecord>
        get() {
            val today = LocalDate.now()
            return listOf(
                DummyRecord(today.minusDays(5).toString(), 6500, 320, 1800),
                DummyRecord(today.minusDays(4).toString(), 8200, 410, 2200),
                DummyRecord(today.minusDays(3).toString(), 5400, 270, 1500),
                DummyRecord(today.minusDays(2).toString(), 9100, 460, 2400),
                DummyRecord(today.minusDays(1).toString(), 7300, 360, 2000)
            )
        }
}