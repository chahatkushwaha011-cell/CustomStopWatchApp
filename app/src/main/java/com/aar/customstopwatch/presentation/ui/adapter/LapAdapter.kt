package com.aar.customwatch.presentation.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.aar.customwatchapp.databinding.ItemLapBinding

/**
 * Adapter class responsible for displaying a list of lap times in a RecyclerView.
 *
 * It extends ListAdapter for efficient list updates using DiffUtil.
 * Each item represents a single lap with its number and formatted time.
 */
class LapAdapter : ListAdapter<Long, LapAdapter.LapViewHolder>(DIFF_CALLBACK) {

    companion object {
        /**
         * DiffUtil callback used by ListAdapter to compute minimal changes between lists.
         *
         * This ensures smooth RecyclerView updates (only changed items rebind).
         */
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<Long>() {
            override fun areItemsTheSame(oldItem: Long, newItem: Long) = oldItem == newItem
            override fun areContentsTheSame(oldItem: Long, newItem: Long) = oldItem == newItem
        }
    }

    /**
     * Called when RecyclerView needs a new ViewHolder.
     *
     * @param parent The parent ViewGroup
     * @param viewType The type of the new View
     */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LapViewHolder {
        val binding = ItemLapBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return LapViewHolder(binding)
    }

    /**
     * Binds data to the ViewHolder at a given position.
     *
     * @param holder The ViewHolder to bind data to.
     * @param position The position of the item in the list.
     */
    override fun onBindViewHolder(holder: LapViewHolder, position: Int) {
        // Lap numbers start from 1 (position + 1)
        holder.bind(getItem(position), position + 1)
    }

    /**
     * ViewHolder class representing a single lap item.
     *
     * It uses ViewBinding (ItemLapBinding) for type-safe access to views.
     */
    class LapViewHolder(private val binding: ItemLapBinding) : RecyclerView.ViewHolder(binding.root) {

        /**
         * Binds a single lap’s data (lap number and time) to the views.
         *
         * @param timeInMillis The lap time in milliseconds.
         * @param lapNumber The current lap number.
         */
        fun bind(timeInMillis: Long, lapNumber: Int) {
            // Convert milliseconds into minutes, seconds, and centiseconds (two digits)
            val minutes = timeInMillis / 1000 / 60
            val seconds = timeInMillis / 1000 % 60
            val millis = (timeInMillis % 1000) / 10

            // Display formatted values
            binding.tvLapNumber.text = "Lap $lapNumber"
            binding.tvLapTime.text = "%02d:%02d.%02d".format(minutes, seconds, millis)
        }
    }
}
