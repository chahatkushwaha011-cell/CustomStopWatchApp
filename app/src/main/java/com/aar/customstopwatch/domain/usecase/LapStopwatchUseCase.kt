package com.aar.customstopwatch.domain.usecase

import com.aar.customstopwatch.domain.repository.StopwatchRepository
/**
 * UseCase responsible for recording lap times.
 */
class LapStopwatchUseCase(private val repository: StopwatchRepository) {
    operator fun invoke(): List<Long> = repository.lap()
}
