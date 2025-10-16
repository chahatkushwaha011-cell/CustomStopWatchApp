package com.aar.customstopwatch.domain.usecase

import com.aar.customstopwatch.domain.repository.StopwatchRepository
/**
 * UseCase responsible for resetting the stopwatch.
 */
class ResetStopwatchUseCase(private val repository: StopwatchRepository) {
    operator fun invoke() = repository.reset()
}
