package com.example.calculadorabasica

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculadorabasica.ui.theme.CalculadoraBasicaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculadoraBasicaTheme {
                CalculadoraBasica()
            }
        }
    }
}

@Composable
fun CalculadoraBasica() {
    var num1 by remember { mutableStateOf<String>("") }
    var num2 by remember { mutableStateOf<String>("") }
    var resultado by remember { mutableStateOf<String>("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)

    ) {
        TextField(
            modifier = Modifier.padding(10.dp),
            value = num1,
            onValueChange = { newText : String -> num1 = newText },
            label = { Text("Número 1") })

        TextField(
            modifier = Modifier.padding(10.dp),
            value = num2,
            onValueChange = { newText : String -> num2 = newText },
            label = { Text("Número 2") })

        Row(
            modifier = Modifier
                .padding(10.dp),

        ) {
            Button(
                onClick = {
                    resultado = (num1.toFloat() + num2.toFloat()).toString()
                }
            ) {
                Text("SUMAR")
            }

            Button(
                onClick = {
                    resultado = (num1.toFloat() - num2.toFloat()).toString()
                }
            ) {
                Text("RESTAR")
            }
        }

        Row(
            modifier = Modifier
                .padding(10.dp)
        ) {
            Button(
                onClick = {
                    resultado = (num1.toFloat() * num2.toFloat()).toString()
                }
            ) {
                Text("MULTI")
            }

            Button(
                onClick = {
                    if (num2.toInt() == 0) {
                        resultado = "ERROR: DIVISIÓN POR 0"
                    } else {
                        resultado = (num1.toFloat() / num2.toFloat()).toString()
                    }
                }
            ) {
                Text("DIVIDIR")
            }
        }

        Text(
            modifier = Modifier.padding(10.dp),
            fontSize = 25.sp,
            text = "Resultado: " + resultado
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CalculadoraBasicaTheme {
        CalculadoraBasica()
    }
}