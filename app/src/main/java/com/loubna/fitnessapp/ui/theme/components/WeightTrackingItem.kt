package com.loubna.fitnessapp.ui.theme.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.loubna.fitnessapp.moldels.WeightTracking
import com.loubna.fitnessapp.ui.theme.FitnessAppTheme
import com.loubna.fitnessapp.ui.theme.GrisOscuro
import com.loubna.fitnessapp.ui.theme.TarjetaLavanda

@Composable
fun WeightTrackingItem(weightTracking: WeightTracking) {
    Row(Modifier.fillMaxWidth().padding(8.dp)) {
        Text(text = formatDate(weightTracking.data),
            modifier = Modifier.weight(1f))
        Text(text = "${weightTracking.pes} Kg",
            modifier = Modifier.weight(1f))
    }
}

@Preview(showBackground = true)
@Composable
fun WeightTrackingItemPreview() {
    var weightTracking = WeightTracking(System.currentTimeMillis(), 75.0)
    FitnessAppTheme {
        WeightTrackingItem(weightTracking)
    }
}
