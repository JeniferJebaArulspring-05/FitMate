package com.example.fitmate

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun DashboardScreen(steps: Int) {

    val calories = (steps * 0.04).toInt()

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(id = R.drawable.fitmate_bg),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0x88000000))
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                " FitMate",
                color = Color.White,
                style = MaterialTheme.typography.headlineLarge
            )

            Spacer(modifier = Modifier.height(25.dp))

            // 🟢 Steps Card
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF082F0A)
                )
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("🚶 Steps Today", color = Color.White)
                    Text("$steps steps", color = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(15.dp))

            // 🟢 Calories Card
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF082F0A)
                )
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("🔥 Calories Burned", color = Color.White)
                    Text("$calories kcal", color = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            LinearProgressIndicator(
                progress = (steps % 10000) / 10000f,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp),
                color = Color.Green
            )
        }
    }
}