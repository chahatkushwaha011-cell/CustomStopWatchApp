package com.aar.customstopwatch.domain.usecase

import com.aar.customstopwatch.domain.repository.StopwatchRepository
/**
 * UseCase responsible for stopping the stopwatch.
 */
class StopStopwatchUseCase(private val repository: StopwatchRepository) {
    operator fun invoke() = repository.stop()
}
