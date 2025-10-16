package com.aar.customstopwatch.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aar.customstopwatch.domain.model.StopwatchState
import com.aar.customstopwatch.domain.usecase.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel responsible for handling stopwatch logic and exposing UI state.
 *
 * It acts as the middle layer between the UI (Fragment) and the Domain (UseCases).
 *
 * Responsibilities:
 *  - Observe stopwatch time and laps in real time
 *  - Expose a single state object (StopwatchState)
 *  - Handle user actions (start, stop, reset, lap)
 */
class StopwatchViewModel(
    private val startUseCase: StartStopwatchUseCase,
    private val stopUseCase: StopStopwatchUseCase,
    private val resetUseCase: ResetStopwatchUseCase,
    private val lapUseCase: LapStopwatchUseCase,
    private val observeTimeUseCase: ObserveStopwatchUseCase,
    private val observeLapsUseCase: ObserveLapsUseCase
) : ViewModel() {

    /**
     * Backing property for the stopwatch UI state.
     *
     * - MutableStateFlow holds the current state internally.
     * - StateFlow exposes it as an immutable observable to the UI.
     */
    private val _state = MutableStateFlow(StopwatchState())
    val state: StateFlow<StopwatchState> = _state

    /**
     * Initialize the ViewModel by observing stopwatch time and lap updates.
     *
     * Both are collected as flows from the repository layer via use cases.
     */
    init {
        observeTime()
        observeLaps()
    }

    /**
     * Observe stopwatch time in real-time.
     *
     * Each new time emission updates the `timeInMillis` in the current state.
     */
    private fun observeTime() = viewModelScope.launch {
        observeTimeUseCase().collect { time ->
            _state.value = _state.value.copy(timeInMillis = time)
        }
    }

    /**
     * Observe lap list in real-time.
     *
     * Each emission updates the `laps` property of the state.
     */
    private fun observeLaps() = viewModelScope.launch {
        observeLapsUseCase().collect { laps ->
            _state.value = _state.value.copy(laps = laps)
        }
    }

    /**
     * Starts the stopwatch.
     *
     * Delegates the action to the StartStopwatchUseCase.
     */
    fun start() = viewModelScope.launch { startUseCase() }

    /**
     * Stops/pauses the stopwatch.
     */
    fun stop() = viewModelScope.launch { stopUseCase() }

    /**
     * Resets the stopwatch time and clears laps.
     */
    fun reset() = viewModelScope.launch { resetUseCase() }

    /**
     * Records the current lap time.
     */
    fun lap() = viewModelScope.launch { lapUseCase() }
}
