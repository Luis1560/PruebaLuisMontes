package com.example.pruebaluismontes

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import com.example.pruebaluismontes.domain.repository.CharacterRepository
import com.example.pruebaluismontes.ui.theme.PruebaLuisMontesTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity(){
    @Inject lateinit var repository: CharacterRepository
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        lifecycleScope.launch {
            try {
                val page = repository.getCharacters(page = 1)
                Log.d("API_TEST", "Personajes Recibidos: ${page.characters.size}")
                Log.d("API_TEST", "Primer Personaje: ${page.characters[0].name}")
                Log.d("API_TEST", "¿Hay sig pag?: ${page.hasNextPage}")
                Log.d("API_TEST", "Modelo de dominio: ${page.characters[0]}")
            } catch (e: Exception) {
                Log.e("API_TEST", "Error: ${e.message}")
            }
        }
        enableEdgeToEdge()
        setContent {
            PruebaLuisMontesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PruebaLuisMontesTheme {
        Greeting("Android")
    }
}