

package com.example.simplecalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    private val calculatorViewModel by viewModels<CalculatorViewModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculatorApp(calculatorViewModel)
        }
    }
}

@Composable
fun CalculatorApp(calculatorViewModel: CalculatorViewModel) {


    val expression = calculatorViewModel.userExpression.collectAsState().value
    val result = calculatorViewModel.result.collectAsState().value

    val buttons = listOf(
        listOf("AC", "C", "%", "/"),
        listOf("7", "8", "9", "*"),
        listOf("4", "5", "6", "-"),
        listOf("1", "2", "3", "+"),
        listOf("00", "0", ".", "=")
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFECEFF1))
            .padding(8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .align(Alignment.BottomCenter),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Display Expression
            Text(
                text = expression,
                fontSize = 36.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                textAlign = TextAlign.End,
                color = Color(0xFF212121)
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Display Result
            Text(
                text = result,
                fontSize = 54.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                textAlign = TextAlign.End,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Buttons Grid
            buttons.forEach { row ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    row.forEach { label ->
                        Button(
                            onClick = {
                                calculatorViewModel.onButtonClick(label)
                            },
                            modifier = Modifier.size(80.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = getButtonColor(label))
                        ) {
                            Text(
                                text = label,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

fun getButtonColor(label: String): Color {
    return when (label) {
        "%", "/", "*", "-", "+", "=", "." -> Color(0xFF1976D2) // Operator buttons
        "C", "AC" -> Color(0xFFFF9800)     // Clear buttons
        else -> Color(0xFF2196F3)          // Number buttons
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCalculatorApp(){
    CalculatorApp(calculatorViewModel = CalculatorViewModel())
}
