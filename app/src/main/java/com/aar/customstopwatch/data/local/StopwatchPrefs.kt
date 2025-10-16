package com.aar.customstopwatch.data.local

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Create a DataStore instance tied to the context
private val Context.dataStore by preferencesDataStore("stopwatch_prefs")

/**
 * Class responsible for persisting stopwatch state using DataStore.
 *
 * Stores:
 *  - Elapsed time in milliseconds
 *  - Lap times (as CSV string)
 *  - Running state (true/false)
 *
 * Exposes a Flow to observe saved state in real time.
 */
class StopwatchPrefs(context: Context) {

    private val ds = context.dataStore

    companion object {
        val KEY_TIME = longPreferencesKey("time_in_millis")    // Stores elapsed time
        val KEY_LAPS = stringPreferencesKey("laps")           // Stores laps as CSV
        val KEY_RUNNING = booleanPreferencesKey("is_running") // Stopwatch running state
    }

    /**
     * Saves the current stopwatch state to DataStore.
     *
     * @param timeInMillis Current elapsed time
     * @param laps List of lap times
     * @param isRunning Whether the stopwatch is currently running
     */
    suspend fun saveState(timeInMillis: Long, laps: List<Long>, isRunning: Boolean) {
        ds.edit { prefs ->
            prefs[KEY_TIME] = timeInMillis
            prefs[KEY_LAPS] = laps.joinToString(",") // Convert List<Long> to CSV string
            prefs[KEY_RUNNING] = isRunning
        }
    }

    /**
     * Flow that emits the current stopwatch state.
     *
     * Emits a Triple of:
     *  1. Elapsed time (Long)
     *  2. List of lap times (List<Long>)
     *  3. Running state (Boolean)
     *
     * Collecting this Flow allows real-time restoration of state on app start.
     */
    val stopwatchStateFlow: Flow<Triple<Long, List<Long>, Boolean>> = ds.data.map { prefs ->
        val time = prefs[KEY_TIME] ?: 0L
        val laps = prefs[KEY_LAPS]?.split(",")?.mapNotNull { it.toLongOrNull() } ?: emptyList()
        val running = prefs[KEY_RUNNING] ?: false
        Triple(time, laps, running)
    }
}
