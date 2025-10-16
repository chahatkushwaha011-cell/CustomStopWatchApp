package com.aar.customstopwatch.presentation.ui

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.aar.customstopwatch.data.local.StopwatchPrefs
import com.aar.customstopwatch.data.repository.StopwatchRepositoryImpl
import com.aar.customstopwatch.domain.usecase.*
import com.aar.customstopwatch.presentation.viewModel.StopwatchViewModel
import com.aar.customwatch.presentation.ui.adapter.LapAdapter
import com.aar.customwatch.presentation.viewModel.StopwatchViewModelFactory
import com.aar.customwatchapp.databinding.FragmentStopwatchBinding
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

/**
 * Fragment responsible for displaying and managing the stopwatch UI.
 *
 * Follows MVVM architecture:
 *  - ViewModel handles logic and state
 *  - Fragment observes state changes and updates UI
 *  - Repository handles data persistence and business logic
 */
class StopwatchFragment : Fragment() {

    // ViewBinding instance for accessing layout views safely
    private var _binding: FragmentStopwatchBinding? = null
    private val binding get() = _binding!!

    // Adapter for displaying lap times
    private lateinit var lapAdapter: LapAdapter

    /**
     * Lazily initialize ViewModel with all necessary UseCases.
     *
     * This uses a custom ViewModelFactory for dependency injection.
     * Repositories and UseCases are created only after context is available.
     */
    private val viewModel: StopwatchViewModel by viewModels {
        val prefs = StopwatchPrefs(requireContext())
        val repository = StopwatchRepositoryImpl.getInstance(prefs)
        StopwatchViewModelFactory(
            StartStopwatchUseCase(repository),
            StopStopwatchUseCase(repository),
            ResetStopwatchUseCase(repository),
            LapStopwatchUseCase(repository),
            ObserveStopwatchUseCase(repository),
            ObserveLapsUseCase(repository)
        )
    }

    // Inflate the layout using ViewBinding
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ) = FragmentStopwatchBinding.inflate(inflater, container, false)
        .also { _binding = it }
        .root

    // Once view is created, set up UI components and state observers
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        setupRecyclerView()
        setupListeners()
        observeState()
    }

    /**
     * Initialize RecyclerView for displaying lap times.
     * Uses a vertical LinearLayoutManager and LapAdapter.
     */
    private fun setupRecyclerView() {
        lapAdapter = LapAdapter()
        binding.lapList.layoutManager = LinearLayoutManager(requireContext())
        binding.lapList.adapter = lapAdapter
    }

    /**
     * Set up button click listeners to trigger corresponding ViewModel actions.
     */
    private fun setupListeners() {
        binding.btnStart.setOnClickListener { viewModel.start() }
        binding.btnStop.setOnClickListener { viewModel.stop() }
        binding.btnReset.setOnClickListener { viewModel.reset() }
        binding.btnLap.setOnClickListener { viewModel.lap() }
    }

    /**
     * Observe stopwatch state from ViewModel and update UI reactively.
     *
     * Collects StateFlow from ViewModel and updates:
     *  - Time display
     *  - Circular progress animation
     *  - Lap list
     */
    private fun observeState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.state.collect { state ->
                updateTimeDisplay(state.timeInMillis)
                updateCircularProgress(state.timeInMillis)
                lapAdapter.submitList(state.laps)
            }
        }
    }

    /**
     * Converts elapsed time (milliseconds) into a formatted stopwatch display.
     *
     * Format:
     *  - "HH:MM:SS" if hours are present
     *  - "MM:SS" otherwise
     *  - Milliseconds displayed separately as two digits
     */
    private fun updateTimeDisplay(timeInMillis: Long) {
        val hours = TimeUnit.MILLISECONDS.toHours(timeInMillis)
        val minutes = TimeUnit.MILLISECONDS.toMinutes(timeInMillis) % 60
        val seconds = TimeUnit.MILLISECONDS.toSeconds(timeInMillis) % 60
        val milliseconds = (timeInMillis % 1000) / 10

        val timeText = if (hours > 0) {
            String.format("%02d:%02d:%02d", hours, minutes, seconds)
        } else {
            String.format("%02d:%02d", minutes, seconds)
        }

        binding.tvTime.text = timeText
        binding.tvMilliseconds.text = String.format("%02d", milliseconds)
    }

    /**
     * Updates a circular progress indicator based on the current seconds value (0–60 loop).
     *
     * This provides a visual representation of time progression.
     */
    private fun updateCircularProgress(timeInMillis: Long) {
        val seconds = (TimeUnit.MILLISECONDS.toSeconds(timeInMillis) % 60).toInt()
        binding.circularProgress.progress = seconds
    }

    /**
     * Clear the ViewBinding reference when the view is destroyed
     * to avoid memory leaks.
     */
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
