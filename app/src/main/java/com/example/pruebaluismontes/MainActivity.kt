package com.example.pruebaluismontes

import android.app.Application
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
import com.example.pruebaluismontes.data.mapper.toDomain
import com.example.pruebaluismontes.data.remote.RickAndMortyApi
import com.example.pruebaluismontes.ui.theme.PruebaLuisMontesTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@AndroidEntryPoint
class MainActivity : ComponentActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val retrofit = Retrofit.Builder()
            .baseUrl("https://rickandmortyapi.com/api/")      // parte común de todas las URLs
            .addConverterFactory(GsonConverterFactory.create()) // JSON → DTOs con Gson
            .build()

        val api =
            retrofit.create(RickAndMortyApi::class.java)  // Retrofit genera la implementación

        lifecycleScope.launch {
            try {
                val response = api.getCharacters(page = 1)
                Log.d("API_TEST", "Personajes Recibidos: ${response.results.size}")
                Log.d("API_TEST", "Primer Personaje: ${response.results[0].name}")
                Log.d("API_TEST", "Siguiente Página: ${response.info.next}")
                val rick = response.results[0].toDomain()
                Log.d("API_TEST", "Modelo de dominio: $rick")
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