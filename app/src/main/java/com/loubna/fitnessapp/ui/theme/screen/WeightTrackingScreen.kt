package com.loubna.fitnessapp.ui.theme.screen

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.loubna.fitnessapp.R
import com.loubna.fitnessapp.Tools.CalcularIMC
import com.loubna.fitnessapp.moldels.WeightTracking
import com.loubna.fitnessapp.ui.theme.FitnessAppTheme
import com.loubna.fitnessapp.ui.theme.GrisOscuro
import com.loubna.fitnessapp.ui.theme.NaranjaEnergia
import com.loubna.fitnessapp.ui.theme.VerdeClaro
import com.loubna.fitnessapp.ui.theme.VerdeDeporte
import com.loubna.fitnessapp.ui.theme.components.WeightTrackingItem
import java.util.Locale

@Composable
fun WeightTrackingScreen(
    pesActual: Double,
    pesObjectiu: Double,
    alcada: Int
) {
    val tag = "WeightTrackingScreen"
    val weightTrackingList = remember { mutableStateListOf<WeightTracking>() }
    var pesNouText by remember { mutableStateOf(pesActual.toString()) }
    var pesActualState by remember { mutableStateOf(pesActual) }

    Column(Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp, start = 8.dp, end = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Card 1: Pes actual
            Card(
                modifier = Modifier
                    .weight(1f)
                    .height(145.dp)
                    .padding(4.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Surface(
                        shape = CircleShape,
                        color = VerdeClaro,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_pes),
                            contentDescription = null,
                            tint = VerdeDeporte,
                            modifier = Modifier
                                .padding(8.dp)
                                .size(24.dp)
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "Pes actual",
                        fontSize = 12.sp,
                        color = GrisOscuro.copy(alpha = 0.7f),
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = "${pesActualState.toInt()} kg",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = GrisOscuro,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(16.dp))
                }
            }

            // Card 2: Pes objectiu
            Card(
                modifier = Modifier
                    .weight(1f)
                    .height(145.dp)
                    .padding(4.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Surface(
                        shape = CircleShape,
                        color = Color(0xFFFFF0E6),
                        modifier = Modifier.size(40.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_objectiu),
                            contentDescription = null,
                            tint = NaranjaEnergia,
                            modifier = Modifier
                                .padding(8.dp)
                                .size(24.dp)
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "Pes objectiu",
                        fontSize = 12.sp,
                        color = GrisOscuro.copy(alpha = 0.7f),
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = "${pesObjectiu.toInt()} kg",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = GrisOscuro,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(16.dp))
                }
            }

            // Card 3: IMC
            Card(
                modifier = Modifier
                    .weight(1f)
                    .height(145.dp)
                    .padding(4.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Surface(
                        shape = CircleShape,
                        color = VerdeClaro,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.BarChart,
                            contentDescription = null,
                            tint = VerdeDeporte,
                            modifier = Modifier
                                .padding(7.dp)
                                .size(26.dp)
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "IMC",
                        fontSize = 12.sp,
                        color = GrisOscuro.copy(alpha = 0.7f),
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(2.dp))
                    val imc = CalcularIMC.calcularIMC(pesActualState, alcada)
                    val imcFormatted = String.format(Locale.US, "%.1f", imc)
                    Text(
                        text = imcFormatted,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = GrisOscuro,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = getSituacioImc(imc),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = getImcColor(imc),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        Text(
            "Registra un nou pes",
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 16.dp, top = 16.dp)
        )

        OutlinedTextField(
            value = pesNouText,
            onValueChange = { pesNouText = it },
            label = { Text("Pes en Kg") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        )

        Button(
            onClick = {
                val pesDouble = pesNouText.replace(',', '.').toDoubleOrNull()
                if (pesDouble != null && pesDouble > 0.0) {
                    // Data enregistrada automàticament
                    val data = System.currentTimeMillis()
                    val weightTracking = WeightTracking(data, pesDouble)
                    weightTrackingList.add(0, weightTracking)
                    pesActualState = pesDouble
                    Log.i(tag, "Object weightTracking: $weightTracking")
                    Log.i(tag, "List weightTracking: $weightTrackingList")
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            Text("Guardar pes")
        }

        Text(
            "Evolució del pes",
            Modifier.padding(start = 16.dp, end = 16.dp, top = 24.dp, bottom = 8.dp),
            fontWeight = FontWeight.Bold
        )

        // Quadrat buit per a la gràfica d'evolució
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp)
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize())
        }

        Text(
            text = "Últims registres",
            Modifier.padding(start = 16.dp, end = 16.dp, top = 24.dp, bottom = 8.dp),
            fontWeight = FontWeight.Bold
        )

        LazyColumn(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth()
                .weight(1f)
        ) {
            items(
                items = weightTrackingList,
                key = { weightTracking -> weightTracking.data }
            ) { weightTracking ->
                WeightTrackingItem(weightTracking)
            }
        }
    }
}

private fun getSituacioImc(imc: Double): String {
    return when {
        imc <= 0.0 -> ""
        imc < 18.5 -> "Baix pes"
        imc < 25.0 -> "Normal"
        imc < 30.0 -> "Sobrepès"
        else -> "Obesitat"
    }
}

private fun getImcColor(imc: Double): Color {
    return when {
        imc < 18.5 -> NaranjaEnergia
        imc < 25.0 -> VerdeDeporte
        imc < 30.0 -> NaranjaEnergia
        else -> Color.Red
    }
}

@Preview(showBackground = true)
@Composable
fun WeightTrackingScreenPreview() {
    FitnessAppTheme {
        WeightTrackingScreen(
            pesActual = 55.5,
            pesObjectiu = 50.0,
            alcada = 160
        )
    }
}