package com.aar.customstopwatch.domain.usecase

import com.aar.customstopwatch.domain.repository.StopwatchRepository
import kotlinx.coroutines.flow.Flow
/**
 * UseCase responsible for observing lap times in real-time.
 *
 * This emits updates whenever a new lap is added or existing laps change.
 * It allows the UI to reactively display a list of laps using Flow.
 */
class ObserveLapsUseCase(private val repo: StopwatchRepository) {
    operator fun invoke(): Flow<List<Long>> = repo.observeLaps()
}