package com.aar.customstopwatch.domain.usecase

import com.aar.customstopwatch.domain.repository.StopwatchRepository
/**
 * UseCase responsible for starting the stopwatch.
 * This follows the Single Responsibility Principle:
 * one class = one specific business action.
 */
class StartStopwatchUseCase(private val repository: StopwatchRepository) {
    suspend operator fun invoke() = repository.start()
}
