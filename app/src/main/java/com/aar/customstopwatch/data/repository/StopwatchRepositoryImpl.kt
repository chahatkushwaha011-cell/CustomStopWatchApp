package com.aar.customstopwatch.data.repository

import com.aar.customstopwatch.data.local.StopwatchPrefs
import com.aar.customstopwatch.domain.repository.StopwatchRepository
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Implementation of StopwatchRepository.
 * Handles stopwatch logic such as start, stop, reset, and lap tracking.
 * Also persists data using StopwatchPrefs so that the stopwatch state
 * can be restored after app restarts.
 */
class StopwatchRepositoryImpl private constructor(private val prefs: StopwatchPrefs) : StopwatchRepository {

    companion object {
        @Volatile
        private var INSTANCE: StopwatchRepositoryImpl? = null

        // Provides a singleton instance of StopwatchRepositoryImpl
        fun getInstance(prefs: StopwatchPrefs) =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: StopwatchRepositoryImpl(prefs).also { INSTANCE = it }
            }
    }

    // Flow to hold and emit elapsed time
    private val _elapsedTime = MutableStateFlow(0L)

    // Flow to hold and emit list of lap times
    private val _lapTimes = MutableStateFlow<List<Long>>(emptyList())

    // Coroutine job used for running stopwatch updates
    private var job: Job? = null

    // Variables to manage stopwatch timing
    private var startTime = 0L
    private var offset = 0L
    private val lapTimes = mutableListOf<Long>()
    private var isRunning = false

    init {
        // Restore saved stopwatch state when repository is initialized
        CoroutineScope(Dispatchers.IO).launch {
            prefs.stopwatchStateFlow.collect { (time, laps, running) ->
                _elapsedTime.value = time
                lapTimes.clear()
                lapTimes.addAll(laps)
                _lapTimes.value = laps
                offset = time
                isRunning = running
                if (running) start() // Resume stopwatch if it was running
            }
        }
    }

    // Observe elapsed time as a Flow
    override fun observeStopwatch() = _elapsedTime.asStateFlow()

    // Observe laps as a Flow
    override fun observeLaps() = _lapTimes.asStateFlow()

    // Starts the stopwatch and updates elapsed time every 10ms
    override suspend fun start() {
        if (job == null) {
            startTime = System.currentTimeMillis() - offset
            job = CoroutineScope(Dispatchers.Default).launch {
                while (isActive) {
                    val current = System.currentTimeMillis() - startTime
                    _elapsedTime.value = current
                    prefs.saveState(current, lapTimes, true)
                    delay(10)
                }
            }
            isRunning = true
        }
    }

    // Stops the stopwatch and saves the current time
    override fun stop() {
        job?.cancel()
        job = null
        offset = _elapsedTime.value
        isRunning = false
        CoroutineScope(Dispatchers.IO).launch {
            prefs.saveState(_elapsedTime.value, lapTimes, false)
        }
    }

    // Resets the stopwatch and clears all laps
    override fun reset() {
        stop()
        _elapsedTime.value = 0L
        offset = 0L
        lapTimes.clear()
        _lapTimes.value = lapTimes.toList()
        CoroutineScope(Dispatchers.IO).launch {
            prefs.saveState(0L, emptyList(), false)
        }
    }

    // Records a lap time and updates storage
    override fun lap(): List<Long> {
        lapTimes.add(_elapsedTime.value)
        _lapTimes.value = lapTimes.toList()
        CoroutineScope(Dispatchers.IO).launch {
            prefs.saveState(_elapsedTime.value, lapTimes, isRunning)
        }
        return lapTimes.toList()
    }
}
