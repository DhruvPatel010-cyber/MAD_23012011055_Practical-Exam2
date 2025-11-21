package com.example.mad_23012011055_practical_exam2.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.example.mad_23012011055_practical_exam2.ui.theme.TechConferenceTheme

@Composable
fun LoadingCircle(size: Dp = 48.dp) {
    CircularProgressIndicator(modifier = Modifier.size(size))
}

/* Preview */
@Preview(showBackground = true)
@Composable
fun LoadingCirclePreview() {
    TechConferenceTheme {
        LoadingCircle(size = 64.dp)
    }
}
