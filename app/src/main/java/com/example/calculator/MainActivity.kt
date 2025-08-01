package com.example.calculator

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import net.objecthunter.exp4j.ExpressionBuilder

class MainActivity : AppCompatActivity() {

    private lateinit var tvInput: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvInput = findViewById(R.id.tvInput)

        // List of button IDs
        val buttonIds = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
            R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7,
            R.id.btn8, R.id.btn9, R.id.btnPlus, R.id.btnMinus,
            R.id.btnMultiply, R.id.btnDivide, R.id.btnDot, R.id.btnPercent
        )

        // Handle number and operator buttons
        for (id in buttonIds) {
            findViewById<Button>(id).setOnClickListener {
                tvInput.append((it as Button).text)
            }
        }

        // Clear button
        findViewById<Button>(R.id.btnClear).setOnClickListener {
            tvInput.text = ""
        }

        // Delete button
        findViewById<Button>(R.id.btnDelete).setOnClickListener {
            val text = tvInput.text.toString()
            if (text.isNotEmpty()) {
                tvInput.text = text.dropLast(1)
            }
        }

        // Equals button
        findViewById<Button>(R.id.btnEquals).setOnClickListener {
            calculateResult()
        }
    }

    private fun calculateResult() {
        try {
            var expression = tvInput.text.toString()
            expression = expression.replace("%", "/100")

            val result = ExpressionBuilder(expression).build().evaluate()
            tvInput.text = result.toString()
        } catch (e: Exception) {
            tvInput.text = "Error"
        }
    }
}
