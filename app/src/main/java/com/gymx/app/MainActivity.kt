package com.gymx.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF101114)
private val CardColor = Color(0xFF1C1E23)
private val Accent = Color(0xFFB6F36B)
private val TextWhite = Color(0xFFF5F5F5)
private val Muted = Color(0xFF999DA6)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GymxApp()
        }
    }
}

@Composable
fun GymxApp() {
    var selectedTab by remember { mutableStateOf("Home") }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Background)
                .padding(20.dp)
        ) {
            Text(
                text = "GYMX",
                color = Accent,
                fontSize = 30.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Text(
                text = "YOUR FITNESS COMPANION",
                color = Muted,
                fontSize = 11.sp,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "Welcome back!",
                color = TextWhite,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Ready for a great session?",
                color = Muted,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            FeatureCard("WORKOUT TRACKER", "Plan and record your workouts")
            FeatureCard("EXERCISE ACADEMY", "Learn exercises and proper form")
            FeatureCard("PROGRESS DASHBOARD", "Review your activity over time")
            FeatureCard("REST TIMER", "Manage breaks between sets")
            FeatureCard("NUTRITION ACADEMY", "Explore balanced food choices")
            FeatureCard("AI GYM ASSISTANT", "Get guidance with your questions")

            Spacer(modifier = Modifier.weight(1f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                listOf("Home", "Workout", "Progress", "Profile").forEach { tab ->
                    TextButton(onClick = { selectedTab = tab }) {
                        Text(
                            text = tab,
                            color = if (selectedTab == tab) Accent else Muted
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun FeatureCard(title: String, description: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardColor)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                color = Accent,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(5.dp))
            Text(
                text = description,
                color = TextWhite,
                fontSize = 13.sp
            )
        }
    }
}
