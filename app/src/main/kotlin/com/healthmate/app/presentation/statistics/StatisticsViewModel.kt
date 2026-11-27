package com.healthmate.app.presentation.statistics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.healthmate.app.domain.model.DailyDataPoint
import com.healthmate.app.domain.model.WeeklyStats
import com.healthmate.app.domain.repository.HealthRecordRepository
import com.healthmate.app.domain.util.Result
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.temporal.ChronoUnit

class StatisticsViewModel(
    private val repository: HealthRecordRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(StatisticsUiState())
    val uiState: StateFlow<StatisticsUiState> = _uiState.asStateFlow()

    init {
        loadStats(LocalDate.now().minusDays(6), LocalDate.now())
    }

    fun loadStats(startDate: LocalDate, endDate: LocalDate) {
        _uiState.update { it.copy(isLoading = true, error = null) }

        viewModelScope.launch {
            val startDateStr = startDate.toString()
            val endDateStr = endDate.toString()

            when (val result = repository.getRecordsBetweenDates(startDateStr, endDateStr)) {
                is Result.Success -> {
                    val records = result.data
                    val dataPoints = mutableListOf<DailyDataPoint>()
                    
                    var totalSteps = 0
                    var totalCalories = 0
                    var totalWater = 0

                    // Calculate the number of days in the range
                    val daysBetween = ChronoUnit.DAYS.between(startDate, endDate).toInt() + 1

                    // Generate data points for every day in the range
                    for (i in 0 until daysBetween) {
                        val currentDate = startDate.plusDays(i.toLong())
                        val dateStr = currentDate.toString()
                        val record = records.find { it.date == dateStr }

                        if (record != null) {
                            totalSteps += record.steps
                            totalCalories += record.calories
                            totalWater += record.water
                            dataPoints.add(
                                DailyDataPoint(dateStr, record.steps, record.calories, record.water, true)
                            )
                        } else {
                            dataPoints.add(
                                DailyDataPoint(dateStr, 0, 0, 0, false)
                            )
                        }
                    }

                    val safeDays = if (daysBetween > 0) daysBetween else 1

                    val stats = WeeklyStats(
                        dataPoints = dataPoints,
                        totalSteps = totalSteps,
                        totalCalories = totalCalories,
                        totalWater = totalWater,
                        avgSteps = totalSteps / safeDays,
                        avgCalories = totalCalories / safeDays,
                        avgWater = totalWater / safeDays,
                        startDate = startDateStr,
                        endDate = endDateStr
                    )

                    _uiState.update {
                        it.copy(isLoading = false, weeklyStats = stats)
                    }
                }
                is Result.Error -> {
                    _uiState.update {
                        it.copy(isLoading = false, error = "Failed to load statistics")
                    }
                }
            }
        }
    }
}