package com.example.mad_23012011055_practical_exam2.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.example.mad_23012011055_practical_exam2.R
import com.example.mad_23012011055_practical_exam2.ui.theme.TechConferenceTheme

@Composable
fun HeaderImage(imageRes: Int, contentDescription: String?) {
    Image(
        painter = painterResource(id = imageRes),
        contentDescription = contentDescription,
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
    )
}

/* Preview */
@Preview(showBackground = true)
@Composable
fun HeaderImagePreview() {
    TechConferenceTheme {
        HeaderImage(imageRes = R.drawable.conference_hall, contentDescription = "Preview")
    }
}
