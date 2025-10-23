package com.example.diseodeinterfaz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import com.example.diseodeinterfaz.ui.theme.DiseñodeinterfazTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DiseñodeinterfazTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TarjetaPresentacion()
                }
            }
        }
    }
}

@Composable
fun TarjetaPresentacion() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "👤",
            fontSize = 64.sp
        )
        Text(
            text = "Juan Pablo Jiménez Quintero",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Práctica",
            fontSize = 16.sp,
            color = Color.Gray
        )

        Text(text = "📞 +52 55-75-16-98-24", fontSize = 14.sp)
        Text(text = "🌐 @juanpjq13", fontSize = 14.sp)
        Text(text = "✉️ junjq13@gmail.com", fontSize = 14.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun TarjetaPresentacionPreview() {
    DiseñodeinterfazTheme {
        TarjetaPresentacion()
    }
}
