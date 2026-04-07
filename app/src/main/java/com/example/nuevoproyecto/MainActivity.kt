package com.example.nuevoproyecto


import com.example.nuevoproyecto.ui.theme.NuevoProyectoTheme
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Usamos MaterialTheme en lugar del tema personalizado para evitar errores de importación
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFD2E8D4)
                ) {
                    BusinessCard(
                        fullName = "Anyelina Yolit",
                        title = "Desarrolladora de Software"
                    )
                }
            }
        }
    }
}

@Composable
fun BusinessCard(fullName: String, title: String) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.weight(1f))

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier.size(100.dp).background(Color(0xFF073042)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.android_logo),
                    contentDescription = null,
                    modifier = Modifier.size(80.dp)
                )
            }
            Text(
                text = fullName,
                fontSize = 32.sp,
                fontWeight = FontWeight.Light,
                modifier = Modifier.padding(top = 16.dp)
            )
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF006B3C),
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Column(
            modifier = Modifier.fillMaxWidth().padding(bottom = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ContactRow(icon = Icons.Default.Phone, text = "+51 963291084")
            ContactRow(icon = Icons.Default.Share, text = "@tecsup.edu.pe")
            ContactRow(icon = Icons.Default.Email, text = "anyelina.mamanii@tecsup.edu.pe")
        }
    }
}

@Composable
fun ContactRow(icon: ImageVector, text: String) {
    Row(modifier = Modifier.width(250.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = Color(0xFF006B3C), modifier = Modifier.size(20.dp))
        Text(text, fontSize = 14.sp, modifier = Modifier.padding(start = 20.dp))
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun BusinessCardPreview() {
    MaterialTheme {
        Surface(color = Color(0xFFD2E8D4)) {
            BusinessCard("Joseph Fredy Marcani", "Android Developer")
        }
    }
}