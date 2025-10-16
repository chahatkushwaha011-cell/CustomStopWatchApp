package com.aar.customstopwatch.domain.model

/**
 * This data class is used by the ViewModel to hold and expose the current stopwatch data
 * to the UI layer (Fragment/Activity).
 *
 * It helps in following a **single source of truth** pattern — the UI always reacts
 * to updates in this state instead of managing multiple separate variables.
 */
data class StopwatchState(

    /**
     * Current elapsed time of the stopwatch in milliseconds.
     * Continuously updated while the stopwatch is running.
     */
    val timeInMillis: Long = 0L,

    /**
     * A list of lap times (in milliseconds).
     * Each time the user presses the “Lap” button, the current time is added here.
     */
    val laps: List<Long> = emptyList(),

    /**
     * Indicates whether the stopwatch is currently running or paused.
     * Used by the UI to update button states or animations.
     */
    val isRunning: Boolean = false
)
