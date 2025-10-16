package com.aar.customstopwatch.domain.usecase

import com.aar.customstopwatch.domain.repository.StopwatchRepository
/**
 * UseCase responsible for observing the current stopwatch state in real-time.
 *
 * This typically emits stopwatch time updates (e.g., elapsed time, running/paused state)
 * as a Flow from the repository layer.
 *
 * Using a Flow allows continuous observation of stopwatch data,
 * ideal for updating UI in ViewModel.
 */
class ObserveStopwatchUseCase(private val repository: StopwatchRepository) {
    operator fun invoke() = repository.observeStopwatch()
}
