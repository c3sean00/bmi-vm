package com.example.bmi_vm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bmi_vm.ui.theme.BmivmTheme
import com.example.bmi_vm.ui.theme.GirlyPopPink

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BmivmTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    BmiScreen()
                }
            }
        }
    }
}

@Composable
fun BmiScreen(bmiViewModel: BmiViewModel = viewModel()) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(64.dp))
        Text(
            text = "BMI Calculator",
            style = MaterialTheme.typography.headlineMedium,
            color = GirlyPopPink
        )
        Spacer(modifier = Modifier.height(32.dp))
        OutlinedTextField(
            value = bmiViewModel.height,
            onValueChange = { bmiViewModel.height = it },
            label = { Text("Height (cm)") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = bmiViewModel.weight,
            onValueChange = { bmiViewModel.weight = it },
            label = { Text("Weight (kg)") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { bmiViewModel.calculateBmi() },
            colors = ButtonDefaults.buttonColors(containerColor = GirlyPopPink)
        ) {
            Text("Calculate BMI")
        }
        Spacer(modifier = Modifier.height(16.dp))
        bmiViewModel.bmi?.let {
            Text(text = "BMI: %.2f".format(it))
        }
        Spacer(modifier = Modifier.height(16.dp))
        bmiViewModel.bmiCategory?.let {
            Text(text = it)
        }
    }
}