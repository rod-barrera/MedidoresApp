package com.example.medidoresapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.medidoresapp.ui.theme.MedidoresAppTheme
import com.example.medidoresapp.viewmodel.MedidoresViewModel
import com.example.medidoresapp.viewmodel.MedidoresViewModelFactory

class MainActivity : ComponentActivity() {

    private val viewModel: MedidoresViewModel by viewModels {
        MedidoresViewModelFactory(this)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MedidoresApp(viewModel = viewModel)
        }
    }
}

@Composable
fun MedidoresApp(viewModel: MedidoresViewModel) {
    val navController = rememberNavController()
    val uiState by viewModel.uiState.collectAsState()

    MedidoresAppTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            NavHost(
                navController = navController,
                startDestination = "lista"
            ) {
                composable("lista") {
                    ListScreen(
                        mediciones = uiState.mediciones,
                        onAddClick = { navController.navigate("formulario") }
                    )
                }

                composable("formulario") {
                    FormScreen(
                        onSave = { medidorId, tipo, valorTexto, fecha ->
                            val valor = valorTexto.toDoubleOrNull() ?: 0.0

                            viewModel.agregarMedicion(
                                medidorId = medidorId,
                                tipo = tipo,
                                valor = valor,
                                fecha = fecha
                            )

                            navController.popBackStack()
                        },
                        onCancel = {
                            navController.popBackStack()
                        }
                    )
                }
            }
        }
    }
}