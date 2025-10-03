package com.example.aula10_navigation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.aula10_navigation.ui.theme.Aula10NavigationTheme
import kotlinx.serialization.Serializable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Aula10NavigationTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(10.dp)
                ) {
                    MainNavigation()
                }
            }
        }
    }
}

@Composable
fun MainScreen(navegarTelaDetalhe: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Button(
            onClick = navegarTelaDetalhe
        ) {
            Text(
                text = "Ir para a tela de detalhes"
            )
        }
    }
}

@Composable
fun DetailsScreen(voltarParaMain: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Aqui é a tela de detalhes"
        )
        Button(
            onClick = voltarParaMain
        ) {
            Text(
                text = "Ir para a tela principal"
            )
        }
    }
}

@Serializable
object MainRoute

@Serializable
object DetailsRoute

@Composable
fun MainNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = MainRoute
    ) {
        composable<MainRoute> {
            MainScreen(navegarTelaDetalhe = { navController.navigate(DetailsRoute) })
        }
        composable<DetailsRoute> {
            DetailsScreen(voltarParaMain = { navController.popBackStack() })
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainPreview() {
    Aula10NavigationTheme {
        MainScreen({})
    }
}

@Preview(showBackground = true)
@Composable
fun DetailsPreview() {
    Aula10NavigationTheme {
        DetailsScreen({})
    }
}