
package com.example.tipcalc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tipcalc.ui.theme.TipCalcTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TipCalcTheme {
                TipCalcScreen()
            }
        }
    }
}

@Composable
fun TipCalcScreen() {
    var orderAmount by remember { mutableStateOf("") }
    var dishCount by remember { mutableStateOf("") }
    var tipPercent by remember { mutableFloatStateOf(0f) }
    val dishes = dishCount.toIntOrNull()

    val discount = when {
        dishes == null || dishes <= 0 -> 0
        dishes in 1..2 -> 3
        dishes in 3..5 -> 5
        dishes in 6..10 -> 7
        dishes > 10 -> 10
        else -> 0
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Сумма заказа:")
            Spacer(modifier = Modifier.width(8.dp))
            OutlinedTextField(
                value = orderAmount,
                onValueChange = { orderAmount = it },
                modifier = Modifier.width(150.dp),
                singleLine = true
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Количество блюд:")
            Spacer(modifier = Modifier.width(8.dp))
            OutlinedTextField(
                value = dishCount,
                onValueChange = { dishCount = it },
                modifier = Modifier.width(100.dp),
                singleLine = true
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text("Чаевые: ${tipPercent.toInt()}%")

        Slider(
            value = tipPercent,
            onValueChange = { tipPercent = it },
            valueRange = 0f..25f,
            steps = 24
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("0")
            Text("25")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text("Скидка:")

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            listOf(3, 5, 7, 10).forEach { percent ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    RadioButton(
                        selected = discount == percent,
                        onClick = null
                    )
                    Text("$percent%")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TipCalcScreenPreview() {
    TipCalcTheme {
        TipCalcScreen()
    }
}
