package com.aar.customwatch.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aar.customstopwatch.domain.usecase.*
import com.aar.customstopwatch.presentation.viewModel.StopwatchViewModel

/**
 * Factory class responsible for creating an instance of [StopwatchViewModel]
 * with all required dependencies (UseCases).
 *
 * Since ViewModels should not take parameters directly in their constructor,
 * this factory pattern allows passing custom dependencies safely.
 *
 * It’s used in the Fragment with the `by viewModels { ... }` delegate.
 */
class StopwatchViewModelFactory(
    private val startUseCase: StartStopwatchUseCase,
    private val stopUseCase: StopStopwatchUseCase,
    private val resetUseCase: ResetStopwatchUseCase,
    private val lapUseCase: LapStopwatchUseCase,
    private val observeTimeUseCase: ObserveStopwatchUseCase,
    private val observeLapsUseCase: ObserveLapsUseCase
) : ViewModelProvider.Factory {

    /**
     * Creates a new instance of the requested ViewModel type.
     *
     * @param modelClass The ViewModel class being requested.
     * @return A new [StopwatchViewModel] instance with all dependencies injected.
     */
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        // Type-cast is safe because we know we’re creating a StopwatchViewModel
        @Suppress("UNCHECKED_CAST")
        return StopwatchViewModel(
            startUseCase,
            stopUseCase,
            resetUseCase,
            lapUseCase,
            observeTimeUseCase,
            observeLapsUseCase
        ) as T
    }
}
