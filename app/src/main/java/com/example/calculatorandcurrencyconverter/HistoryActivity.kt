package com.example.calculatorandcurrencyconverter

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.calculatorandcurrencyconverter.databinding.ActivityHistoryBinding

class HistoryActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHistoryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val history = intent.getStringArrayListExtra("history")
        binding.textViewHistory.text = history?.joinToString("\n") ?: "No history available"
    }
}