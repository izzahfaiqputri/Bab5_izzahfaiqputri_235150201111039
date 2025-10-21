package com.example.bab5_izzahfaiqputri_235150201111039

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels // Import untuk viewModels()
import androidx.compose.foundation.layout.* // Import untuk layout
import androidx.compose.material3.* // Import untuk komponen Material3 (Scaffold, Text, Button, dll.)
import androidx.compose.runtime.* // Import untuk composable state (collectAsState, remember)
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.bab5_izzahfaiqputri_235150201111039.QuoteViewModel // Ganti dengan paket QuoteViewModel yang benar
import com.example.bab5_izzahfaiqputri_235150201111039.ui.theme.BAB5_izzahfaiqputri_235150201111039Theme // Theme yang Anda gunakan
class MainActivity : ComponentActivity() {
    // Inisialisasi QuoteViewModel menggunakan delegation 'viewModels()'
    // Ini membutuhkan dependensi activity-ktx (atau androidx.activity:activity-compose)
    private val viewModel: QuoteViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Terapkan Theme aplikasi Anda
            BAB5_izzahfaiqputri_235150201111039Theme {
                // Hapus Scaffold yang tidak diperlukan di sini, langsung tampilkan QuoteScreen
                // Scaffold dapat digunakan di dalam QuoteScreen jika diperlukan AppBar, dll.
                QuoteScreen(viewModel = viewModel)
            }
        }
    }
}

// Composable untuk menampilkan Quote
@Composable
fun QuoteScreen(viewModel: QuoteViewModel) {
    val quote by viewModel.quote.collectAsState()
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = quote, style = MaterialTheme.typography.bodyLarge)
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = { viewModel.fetchQuote() }) {
            Text("Get Random Quote")
        }
    }
}

