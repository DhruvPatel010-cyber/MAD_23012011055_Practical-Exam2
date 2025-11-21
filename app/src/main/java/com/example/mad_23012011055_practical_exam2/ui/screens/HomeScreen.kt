package com.example.mad_23012011055_practical_exam2.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.mad_23012011055_practical_exam2.R

@Composable
fun HomeScreen() {

    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            HomeContent()
        }
    }
}

@Composable
fun HomeContent() {

    // ---------------- HEADER IMAGE ----------------
    Spacer(Modifier.height(20.dp))

    Image(
        painter = painterResource(id = R.drawable.conference_hall),
        contentDescription = "Conference Hall",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .clip(RoundedCornerShape(20.dp))
    )

    Spacer(Modifier.height(16.dp))

    // ---------------- TITLE + STATUS ----------------
    Text(
        text = "Tech Conference 2025",
        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
    )

    Spacer(Modifier.height(6.dp))

    Text(
        text = "Live Updates: Active",
        style = MaterialTheme.typography.bodyLarge,
        color = Color(0xFF1DB954) // Green
    )

    Spacer(Modifier.height(6.dp))

    Text(
        "Mahesana, Gujarat • 2.5 km away",
        style = MaterialTheme.typography.bodyMedium,
        color = Color.Gray
    )

    Spacer(Modifier.height(4.dp))

    Text(
        "Join us for a deep dive into the future of technology.",
        style = MaterialTheme.typography.bodyMedium,
        color = Color.Gray
    )

    Spacer(Modifier.height(26.dp))

    // ---------------- FEATURED SPEAKERS ----------------
    Text(
        "Featured Speakers",
        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold)
    )

    Spacer(Modifier.height(12.dp))

    Row(
        modifier = Modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        repeat(5) { SpeakerCard() }
    }

    Spacer(Modifier.height(30.dp))

    // ---------------- SCHEDULE ----------------
    Text(
        "Schedule",
        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold)
    )

    Spacer(Modifier.height(10.dp))

    ScheduleSection()

    Spacer(Modifier.height(30.dp))

    // ---------------- REVIEWS ----------------
    Text(
        "Attendee Reviews",
        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold)
    )

    Spacer(Modifier.height(12.dp))

    repeat(3) {
        ReviewCard()
        Spacer(Modifier.height(12.dp))
    }
}

@Composable
fun SpeakerCard() {
    Card(
        modifier = Modifier
            .width(160.dp)
            .height(220.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(id = R.drawable.avatar),
                contentDescription = "Speaker",
                modifier = Modifier
                    .size(70.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

            Spacer(Modifier.height(12.dp))

            Text("John Doe", fontWeight = FontWeight.SemiBold)
            Text("AI Specialist", color = Color.Gray, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
fun ScheduleSection() {

    var selected by remember { mutableStateOf("All") }
    val filters = listOf("All", "Keynote", "Workshop", "Networking")

    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        filters.forEach { filter ->
            FilterChip(
                selected = selected == filter,
                onClick = { selected = filter },
                label = { Text(filter) }
            )
        }
    }

    Spacer(Modifier.height(20.dp))

    // Simple example item
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F8F8)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text("10:00 AM - Opening Keynote", fontWeight = FontWeight.Bold)
            Text("Speaker: John Doe", color = Color.Gray)
        }
    }
}

@Composable
fun ReviewCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F8F8)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Image(
                painter = painterResource(id = R.drawable.avatar),
                contentDescription = "User",
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
            )

            Spacer(Modifier.width(12.dp))

            Column {
                Text("4.5 ★★★★★", fontWeight = FontWeight.Bold)
                Text("Amazing event with great insights!", color = Color.Gray)
            }
        }
    }
}
