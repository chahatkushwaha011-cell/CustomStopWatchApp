package com.aar.customstopwatch.domain.repository

import kotlinx.coroutines.flow.Flow

/**
 * Repository interface that defines all the core stopwatch operations.
 */
interface StopwatchRepository {

    /**
     * Starts the stopwatch timer.
     * Should begin emitting time values through [observeStopwatch].
     *
     * Marked as 'suspend' since starting may involve a coroutine delay or background job.
     */
    suspend fun start()

    /**
     * Stops the stopwatch timer.
     * The time emission should pause but retain the last recorded value.
     */
    fun stop()

    /**
     * Resets the stopwatch to zero.
     * Also clears all lap records.
     */
    fun reset()

    /**
     * Records a lap (split time) and returns the updated list of lap times.
     *
     * @return List of all recorded lap times in milliseconds.
     */
    fun lap(): List<Long>

    /**
     * Observes the current stopwatch time in milliseconds.
     *
     * This returns a cold [Flow] that continuously emits updates as time changes.
     */
    fun observeStopwatch(): Flow<Long>

    /**
     * Observes the list of lap times.
     *
     * This [Flow] emits whenever a new lap is added or when laps are reset.
     */
    fun observeLaps(): Flow<List<Long>>
}
