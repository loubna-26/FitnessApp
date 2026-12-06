package com.loubna.fitnessapp.ui.theme.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.loubna.fitnessapp.moldels.WeightTracking
import com.loubna.fitnessapp.ui.theme.FitnessAppTheme

@Composable
fun WeightTrackingItem(weightTracking: WeightTracking) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Text(
            text = formatDate(weightTracking.data),
            modifier = Modifier.weight(1f)
        )
        Text(
            text = "${weightTracking.pes} Kg",
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun WeightTrackingItemPreview() {
    val weightTracking = WeightTracking(System.currentTimeMillis(), 75.0)
    FitnessAppTheme {
        WeightTrackingItem(weightTracking)
    }
}