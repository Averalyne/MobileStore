package com.example.mobilestore.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SplashScreen(onGetStarted: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF1A0A00), Color(0xFF121212))
                )
            )
    ) {
        Text(
            text = "SPORT\nSHOP",
            fontSize = 90.sp,
            fontWeight = FontWeight.Black,
            color = Color.White.copy(alpha = 0.05f),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 80.dp),
            textAlign = TextAlign.Center,
            lineHeight = 90.sp
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            verticalArrangement = Arrangement.Bottom
        ) {
            Box(
                modifier = Modifier
                    .width(48.dp)
                    .height(4.dp)
                    .background(
                        MaterialTheme.colorScheme.primary,
                        RoundedCornerShape(2.dp)
                    )
            )

            Spacer(Modifier.height(16.dp))

            Text(
                text = "LIVE YOUR\nPERFECT",
                fontSize = 42.sp,
                fontWeight = FontWeight.Black,
                color = Color.White,
                lineHeight = 46.sp
            )

            Spacer(Modifier.height(16.dp))

            Text(
                text = "Smart, gorgeous & fashionable\ncollection makes you cool",
                fontSize = 15.sp,
                color = Color.White.copy(alpha = 0.6f),
                lineHeight = 22.sp
            )

            Spacer(Modifier.height(40.dp))

            Button(
                onClick = onGetStarted,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    "Get Started",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(Modifier.height(32.dp))
        }
    }
}