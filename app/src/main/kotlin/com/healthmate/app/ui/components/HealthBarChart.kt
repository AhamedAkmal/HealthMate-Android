package com.healthmate.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.healthmate.app.domain.model.DailyDataPoint
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@Composable
fun HealthBarChart(
    data: List<DailyDataPoint>,
    valueExtractor: (DailyDataPoint) -> Int,
    barColor: Color,
    modifier: Modifier = Modifier
) {
    val maxValue = data.maxOfOrNull { valueExtractor(it) }?.coerceAtLeast(1) ?: 1

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(180.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.Bottom
    ) {
        data.forEachIndexed { index, point ->
            val value = valueExtractor(point)
            val heightFraction = value.toFloat() / maxValue
            
            // Format the label
            val label = if (data.size <= 7) {
                try {
                    LocalDate.parse(point.date).format(DateTimeFormatter.ofPattern("EEE"))
                } catch (e: Exception) {
                    point.date.takeLast(2)
                }
            } else {
                try {
                    LocalDate.parse(point.date).format(DateTimeFormatter.ofPattern("d"))
                } catch (e: Exception) {
                    point.date.takeLast(2)
                }
            }
            
            val displayLabel = if (data.size <= 15 || index % 3 == 0) label else ""

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom
            ) {
                // The Bar Container
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f), // Takes up remaining vertical space above the label
                    contentAlignment = Alignment.BottomCenter
                ) {
                    // The actual Bar
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(0.7f) 
                            .fillMaxHeight(heightFraction.coerceIn(0.01f, 1f)) 
                            .background(
                                color = if (point.hasRecord) barColor else barColor.copy(alpha = 0.2f),
                                shape = RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp)
                            )
                    )
                }
                
                Text(
                    text = displayLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}