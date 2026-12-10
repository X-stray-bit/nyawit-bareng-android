package com.nyawitbareng.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            NyawitBarengApp()
        }
    }
}

private val Background = Color(0xFFF5F7FA)
private val Primary = Color(0xFF4169A1)
private val TextDark = Color(0xFF202B3C)

@Composable
fun NyawitBarengApp() {
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                Text(
                    text = "Nyawit Bareng",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Teman perjalanan belajar bahasa Jepang.",
                    fontSize = 14.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(28.dp))

                Text(
                    text = "Menu Utama",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                )

                Spacer(modifier = Modifier.height(14.dp))

                FeatureCard(
                    title = "OCR Jepang",
                    description = "Kenali teks Jepang dari gambar dan layar."
                )

                FeatureCard(
                    title = "Kamus",
                    description = "Cari kosakata menggunakan kamus Yomitan."
                )

                FeatureCard(
                    title = "Vocabulary Mining",
                    description = "Simpan kosakata, kalimat, dan audio."
                )

                FeatureCard(
                    title = "Riwayat Pencarian",
                    description = "Lihat kembali kosakata yang pernah dicari."
                )

                Spacer(modifier = Modifier.weight(1f))

                Text(
                    text = "Nyawit Bareng • Version 0.1.0",
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }
    }
}

@Composable
fun FeatureCard(
    title: String,
    description: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Text(
                text = title,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = Primary
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = description,
                fontSize = 13.sp,
                color = Color.DarkGray
            )
        }
    }
}
