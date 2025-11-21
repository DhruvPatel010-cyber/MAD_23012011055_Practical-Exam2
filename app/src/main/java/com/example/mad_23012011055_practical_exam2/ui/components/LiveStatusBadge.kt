package com.example.mad_23012011055_practical_exam2.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.example.mad_23012011055_practical_exam2.ui.theme.TechConferenceTheme

@Composable
fun LiveStatusBadge(active: Boolean) {
    val bg = if (active) Color(0xFFE3F2FD) else Color(0xFFF0F0F0)
    val textColor = if (active) Color(0xFF0D47A1) else Color(0xFF666666)
    Box(
        modifier = Modifier
            .wrapContentSize()
            .background(color = bg, shape = RoundedCornerShape(12.dp))
            .padding(horizontal = 12.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(text = if (active) "Live updates: Active" else "Live updates: Offline", color = textColor)
    }
}

/* Preview */
@Preview(showBackground = true)
@Composable
fun LiveStatusBadgePreview() {
    TechConferenceTheme {
        LiveStatusBadge(active = true)
    }
}
