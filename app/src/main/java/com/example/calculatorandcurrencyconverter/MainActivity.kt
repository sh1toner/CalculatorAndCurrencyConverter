package com.example.calculatorandcurrencyconverter

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.calculatorandcurrencyconverter.databinding.ActivityMainBinding
import net.objecthunter.exp4j.ExpressionBuilder

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var lastNumeric: Boolean = false
    private var stateError: Boolean = false
    private var lastDot: Boolean = false
    private val history = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val buttons = listOf(
            binding.button0, binding.button1, binding.button2, binding.button3,
            binding.button4, binding.button5, binding.button6, binding.button7,
            binding.button8, binding.button9, binding.buttonDot
        )

        for (button in buttons) {
            button.setOnClickListener { appendOnExpression(button.text.toString(), true) }
        }

        binding.buttonPlus.setOnClickListener { appendOnExpression("+", false) }
        binding.buttonMinus.setOnClickListener { appendOnExpression("-", false) }
        binding.buttonMultiply.setOnClickListener { appendOnExpression("*", false) }
        binding.buttonDivide.setOnClickListener { appendOnExpression("/", false) }
        binding.buttonEquals.setOnClickListener { calculateResult() }
        binding.buttonClear.setOnClickListener { clear() }
        binding.buttonBackspace.setOnClickListener { backspace() }
        binding.buttonHistory.setOnClickListener { showHistory() }

        binding.buttonCurrencyConverter.setOnClickListener {
            val intent = Intent(this@MainActivity, CurrencyConverterActivity::class.java)
            startActivity(intent)
        }
    }

    private fun appendOnExpression(string: String, canClear: Boolean) {
        if (stateError) {
            binding.editText.text.clear()
            stateError = false
        }
        if (canClear) {
            binding.editText.append(string)
            lastNumeric = true
            lastDot = false
        } else {
            if (lastNumeric && !stateError) {
                binding.editText.append(string)
                lastNumeric = false
                lastDot = false
            }
        }
    }

    private fun calculateResult() {
        if (lastNumeric && !stateError) {
            val expression = binding.editText.text.toString()
            try {
                val result = ExpressionBuilder(expression).build().evaluate()
                binding.editText.setText(result.toString())
                lastDot = true
                // Save to history
                history.add("$expression = $result")
            } catch (ex: Exception) {
                binding.editText.setText("Error")
                stateError = true
                lastNumeric = false
            }
        }
    }

    private fun clear() {
        binding.editText.text.clear()
        lastNumeric = false
        stateError = false
        lastDot = false
    }

    private fun backspace() {
        val length = binding.editText.length()
        if (length > 0) {
            binding.editText.text.delete(length - 1, length)
            // Update the state
            lastNumeric = binding.editText.text.isNotEmpty() && binding.editText.text.last().isDigit()
            stateError = false
            lastDot = binding.editText.text.contains('.')
        }
    }

    private fun showHistory() {
        val intent = Intent(this, HistoryActivity::class.java)
        intent.putStringArrayListExtra("history", history)
        startActivity(intent)
    }
}