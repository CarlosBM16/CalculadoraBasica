package com.example.calculadorabasica

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculadorabasica.ui.theme.CalculadoraBasicaTheme
import androidx.compose.ui.graphics.Color
import kotlinx.coroutines.launch
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.RadioButton
import androidx.compose.ui.Alignment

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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculadoraBasica() {
    var num1 by remember { mutableStateOf<String>("") }
    var num2 by remember { mutableStateOf<String>("") }
    var resultado by remember { mutableStateOf<String>("") }

    var pantallaActual by remember { mutableStateOf("Calculadora") }
    var usarTopBar by remember { mutableStateOf(true) } // Punto 8
    var colorFondo by remember { mutableStateOf(Color.White) } // Punto 8

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }


    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(
                    text = "Menú",
                    modifier = Modifier.padding(16.dp),
                    fontSize = 20.sp
                )
                NavigationDrawerItem(
                    label = {
                        Text("Presentación") },
                    selected = false,
                    onClick = {
                        pantallaActual = "Presentación"
                        scope.launch {
                            drawerState.close()
                        }
                    }
                )
                NavigationDrawerItem(
                    label = {
                        Text("Resultado")
                    },
                    selected = false,
                    onClick = {
                        pantallaActual = "Resultado"
                        scope.launch {
                            drawerState.close()
                        }
                    }
                )
                NavigationDrawerItem(
                    label = {
                        Text("Calculadora")
                    },
                    selected = false,
                    onClick = {
                        pantallaActual = "Calculadora"
                        scope.launch {
                            drawerState.close()
                        }
                    }
                )
                NavigationDrawerItem(
                    label = {
                        Text("Aspecto")
                    }, selected = false,
                    onClick = {
                        pantallaActual = "Aspecto"
                        scope.launch {
                            drawerState.close()
                        }
                    }
                )
            }
        }
    ) {

        Scaffold(
            containerColor = colorFondo,
            snackbarHost = { SnackbarHost(snackbarHostState) },

            topBar = {
                if (usarTopBar) {
                    TopAppBar(
                        title = { Text("Calculadora Básica") },
                        navigationIcon = {
                            IconButton(
                                onClick = {
                                    scope.launch { drawerState.open() }
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Menu,
                                    contentDescription = null
                                )
                            }
                        },
                        actions = {
                            IconButton(onClick = {

                                scope.launch { snackbarHostState.showSnackbar("Esto es una Snackbar") }
                            }) {
                                Icon(Icons.Default.Info, contentDescription = null)
                            }
                        }
                    )
                }
            },

            bottomBar = {
                if (!usarTopBar) {
                    BottomAppBar {
                        IconButton(
                            onClick = { /* No hace nada */ }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Home,
                                contentDescription = null)
                        }
                        Spacer(Modifier.weight(1f))
                        IconButton(
                            onClick = { /* No hace nada */ }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = null)
                        }
                    }
                }
            },

            floatingActionButton = {
                FloatingActionButton(onClick = { /* No hace nada */ }) {
                    Icon(
                        Icons.Default.Add,
                        contentDescription = null
                    )
                }
            },
            floatingActionButtonPosition = FabPosition.Center
        ) { paddingValues ->

            Column(modifier = Modifier.padding(paddingValues).fillMaxSize()) {
                when (pantallaActual) {
                    "Calculadora" -> {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(20.dp)
                        ) {
                            TextField(
                                modifier = Modifier
                                    .padding(10.dp),
                                value = num1,
                                onValueChange = { newText: String -> num1 = newText },
                                label = { Text("Número 1") })

                            TextField(
                                modifier = Modifier
                                    .padding(10.dp),
                                value = num2,
                                onValueChange = { newText: String -> num2 = newText },
                                label = { Text("Número 2") })

                            Row(
                                modifier = Modifier
                                    .padding(10.dp)
                            ) {
                                Button(
                                    onClick = { resultado = (num1.toFloat() + num2.toFloat()).toString()
                                    }
                                ) {
                                    Text("SUMAR")
                                }
                                Button(onClick = { resultado = (num1.toFloat() - num2.toFloat()).toString() }) { Text("RESTAR") }
                            }

                            Row(modifier = Modifier.padding(10.dp)) {
                                Button(
                                    onClick = {
                                        resultado = (num1.toFloat() * num2.toFloat()).toString()
                                    }
                                ) {
                                    Text("MULTI")
                                }
                                Button(
                                    onClick = {
                                        if (num2.toInt() == 0) { resultado = "ERROR: DIVISIÓN POR 0" }
                                        else { resultado = (num1.toFloat() / num2.toFloat()).toString() }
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

                    "Resultado" -> {
                        Column(
                            Modifier.padding(20.dp)
                        ) {
                            Text("Último Resultado:", fontSize = 20.sp)
                            Text(text = resultado, fontSize = 40.sp, color = Color.Blue)
                        }
                    }

                    "Aspecto" -> {
                        Column(Modifier.padding(20.dp)) {
                            Text(
                                text = "Configuración de barras:",
                                fontSize = 18.sp
                            )
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                RadioButton(selected = usarTopBar, onClick = { usarTopBar = true })
                                Text("Top Bar")
                                RadioButton(selected = !usarTopBar, onClick = { usarTopBar = false })
                                Text("Bottom Bar")
                            }
                            Button(onClick = {
                                colorFondo = if (colorFondo == Color.White) Color.Cyan else Color.White
                            }) {
                                Text("Cambiar Color de Fondo")
                            }
                        }
                    }
                    "Presentación" -> {
                        Text("Pantalla de Presentación",
                            modifier = Modifier.padding(20.dp)
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CalculadoraBasicaTheme {
        CalculadoraBasica()
    }
}