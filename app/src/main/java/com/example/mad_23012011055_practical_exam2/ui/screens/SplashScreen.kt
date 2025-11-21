package com.example.mad_23012011055_practical_exam2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import androidx.compose.ui.tooling.preview.Preview
import com.example.mad_23012011055_practical_exam2.ui.components.LoadingCircle
import com.example.mad_23012011055_practical_exam2.ui.theme.TechConferenceTheme

@Composable
fun SplashScreen(onFinish: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(1800)
        onFinish()
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            LoadingCircle(size = 56.dp)
            Spacer(modifier = Modifier.height(18.dp))
            Text(
                text = "Loading event data...",
                style = MaterialTheme.typography.bodyLarge.copy(fontSize = 18.sp)
            )
        }
    }
}

/* Preview */
@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    TechConferenceTheme {
        SplashScreen(onFinish = {})
    }
}
