package com.example.calculatorandcurrencyconverter

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.calculatorandcurrencyconverter.databinding.ActivityCurrencyConverterBinding

class CurrencyConverterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCurrencyConverterBinding
    private val currencies = arrayOf("UAH", "USD", "PLN", "EUR", "GBP")
    private var exchangeRates: Map<String, Map<String, Double>> = emptyMap()

    private var fromCurrencyIndex = 0
    private var toCurrencyIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCurrencyConverterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, currencies)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        binding.spinnerFromCurrency.adapter = adapter
        binding.spinnerToCurrency.adapter = adapter

        binding.spinnerFromCurrency.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                fromCurrencyIndex = position
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                // Do nothing
            }
        }

        binding.spinnerToCurrency.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                toCurrencyIndex = position
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {

            }
        }

        binding.buttonConvert.setOnClickListener {
            val amount = binding.editTextAmount.text.toString().toDoubleOrNull()
            if (amount != null && exchangeRates.isNotEmpty()) {
                val fromCurrency = currencies[fromCurrencyIndex]
                val toCurrency = currencies[toCurrencyIndex]
                val fromRate = exchangeRates[fromCurrency]?.get(toCurrency) ?: 1.0
                val result = amount * fromRate
                binding.textViewResult.text = String.format("Result: %.2f", result)
            } else {
                binding.textViewResult.text = "Invalid amount or rates not loaded"
            }
        }

        loadExchangeRates()
    }

    private fun loadExchangeRates() {
        exchangeRates = mapOf(
            "UAH" to mapOf("USD" to 0.0239, "PLN" to 0.0979, "EUR" to 0.0232, "GBP" to 0.0193),
            "USD" to mapOf("UAH" to 41.76, "PLN" to 3.99, "EUR" to 0.96, "GBP" to 0.81),
            "PLN" to mapOf("UAH" to 10.22, "USD" to 0.25, "EUR" to 0.24, "GBP" to 0.20),
            "EUR" to mapOf("UAH" to 43.12, "USD" to 1.04, "PLN" to 4.17, "GBP" to 0.85),
            "GBP" to mapOf("UAH" to 51.84, "USD" to 1.23, "PLN" to 5.07, "EUR" to 1.17)
        )
        Toast.makeText(this, "Rates loaded", Toast.LENGTH_SHORT).show()
    }
}