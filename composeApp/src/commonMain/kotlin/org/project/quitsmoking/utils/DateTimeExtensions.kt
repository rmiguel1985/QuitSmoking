package org.project.quitsmoking.utils

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TimePickerState
import kotlin.OptIn
import kotlin.time.Duration
import kotlin.time.DurationUnit
import kotlin.time.ExperimentalTime
import kotlin.time.Instant
import kotlin.time.toDuration
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.LocalTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime

@OptIn(ExperimentalMaterial3Api::class)
fun TimePickerState.toFormatedTime(): String {
    val hour = this.hour.toString().padStart(2, '0')
    val minute = this.minute.toString().padStart(2, '0')

    return "$hour:$minute"
}

fun String.getSplitTime(): Pair<Int, Int> {
    val splitTime = this.ifEmpty { "00:00" }.split(":")
    val hour = splitTime.first().toIntOrNull()?: 0
    val time = splitTime.last().toIntOrNull()?: 0

    return hour to time
}

// The date picker saves midnight UTC, so the day must be read in UTC.
@OptIn(ExperimentalTime::class)
fun quitDateTime(dateMillis: Long, time: String): LocalDateTime {
    val (hour, minute) = time.getSplitTime()
    val date = Instant.fromEpochMilliseconds(dateMillis).toLocalDateTime(TimeZone.UTC).date
    return LocalDateTime(date, LocalTime(hour, minute))
}
