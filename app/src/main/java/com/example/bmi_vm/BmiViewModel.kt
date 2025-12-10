package com.example.bmi_vm

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {
    var height by mutableStateOf("")
    var weight by mutableStateOf("")
    var bmi by mutableStateOf<Float?>(null)
    var bmiCategory by mutableStateOf<String?>(null)

    fun calculateBmi() {
        val heightValue = height.toFloatOrNull()
        val weightValue = weight.toFloatOrNull()
        if (heightValue != null && weightValue != null && heightValue > 0) {
            val heightInMeters = heightValue / 100
            val calculatedBmi = weightValue / (heightInMeters * heightInMeters)
            bmi = calculatedBmi
            bmiCategory = when {
                calculatedBmi < 16 -> "Severe Thinness"
                calculatedBmi < 17 -> "Moderate Thinness"
                calculatedBmi < 18.5 -> "Mild Thinness"
                calculatedBmi < 25 -> "Normal"
                calculatedBmi < 30 -> "Overweight"
                calculatedBmi < 35 -> "Obese Class I"
                calculatedBmi < 40 -> "Obese Class II"
                else -> "Obese Class III"
            }
        } else {
            bmi = null
            bmiCategory = null
        }
    }
}