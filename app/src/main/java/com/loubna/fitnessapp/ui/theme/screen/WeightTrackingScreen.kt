package com.loubna.fitnessapp.ui.theme.screen

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.loubna.fitnessapp.Tools.CalcularIMC
import com.loubna.fitnessapp.moldels.WeightTracking
import com.loubna.fitnessapp.ui.theme.FitnessAppTheme
import com.loubna.fitnessapp.ui.theme.FondoPantalla
import com.loubna.fitnessapp.ui.theme.GrisOscuro
import com.loubna.fitnessapp.ui.theme.TarjetaLavanda
import com.loubna.fitnessapp.ui.theme.VerdeDeporte
import com.loubna.fitnessapp.ui.theme.components.WeightTrackingItem
import java.util.Locale

@Composable
fun WeightTrackingScreen(
    pesActual: Double,
    pesObjectiu: Double,
    alcada: Int
) {
    val TAG = "WeightTrackingScreen"
    val weightTrackingList = remember { mutableStateListOf<WeightTracking>() }
    var pesNouText by remember { mutableStateOf(pesActual.toString()) }
    var pesActual by remember { mutableStateOf(pesActual) }
    Column(Modifier.fillMaxWidth()) {
        Row(Modifier.padding(top = 16.dp)) {
            Card(
                Modifier
                    .weight(1f)
                    .padding(8.dp)
            ) {
                Text(
                    text = "pes actual",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "$pesActual Kg",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold
                )
            }
            Card(
                Modifier
                    .weight(1f)
                    .padding(8.dp)
            ) {
                Text(
                    text = "pes objectiu",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "$pesObjectiu Kg",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold
                )
            }
            Card(
                Modifier
                    .weight(1f)
                    .padding(8.dp)
            ) {
                Text(
                    text = "IMC",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                val imc = CalcularIMC.calcularIMC(pesActual, alcada)
                Text(
                    text = imc.toString(),
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        Text("Registra un nou pes",
            fontWeight = FontWeight.Bold
            ,modifier = Modifier.padding(start = 16.dp, top = 16.dp))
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
                val pesDouble = pesNouText.toDoubleOrNull()
                if (pesDouble != null && pesDouble > 0.0) {
                    val data = System.currentTimeMillis()
                    val weightTracking = WeightTracking(data, pesDouble)
                    weightTrackingList.add( weightTracking)
                    //actualitzo el pes
                    pesActual = pesDouble
                    Log.i(TAG, "Object weightTracking: $weightTracking")
                    Log.i(TAG, "List weightTracking: $weightTrackingList")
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
            Modifier.padding(start = 16.dp, end = 16.dp, top = 32.dp, bottom = 16.dp)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        )
        Text(
            text = "Últims registres",
            Modifier.padding(start = 16.dp, end = 16.dp, top = 32.dp, bottom = 16.dp)
        )
        LazyColumn(
            modifier = Modifier.padding(horizontal = 16.dp)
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
