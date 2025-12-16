package com.example.bmiapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import java.text.DecimalFormat

class BmiViewModel : ViewModel() {
    var heightInput by mutableStateOf("")
    var weightInput by mutableStateOf("")
    val bmiFormatted: String
        get() {
            val height = heightInput.toFloatOrNull() ?: 0.0f
            val weight = weightInput.toIntOrNull() ?: 0

            val bmi = if (weight > 0 && height > 0) weight / (height * height) else 0.0

            val formatter = DecimalFormat("0.00")
            return formatter.format(bmi).replace(',', '.')
        }
}