package com.aar.customwatchapp


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.aar.customstopwatch.presentation.ui.StopwatchFragment
import com.aar.customwatchapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportFragmentManager.beginTransaction()
            .replace(binding.container.id, StopwatchFragment())
            .commit()
    }
}
