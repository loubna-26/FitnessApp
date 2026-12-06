package com.loubna.fitnessapp.ui.theme.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.loubna.fitnessapp.ui.theme.FitnessAppTheme
import com.loubna.fitnessapp.ui.theme.FondoPantalla
import com.loubna.fitnessapp.ui.theme.GrisOscuro
import com.loubna.fitnessapp.ui.theme.VerdeClaro
import com.loubna.fitnessapp.ui.theme.VerdeDeporte

@Composable
fun RoutineScreen(
    onAfegirRutinaClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoPantalla)
            .padding(16.dp)
    ) {
        Text(
            text = "Les meves Rutines",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = GrisOscuro
        )

        Spacer(Modifier.height(4.dp))

        Text(
            text = "Gestiona les teves rutines d'entrenament",
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            color = GrisOscuro.copy(alpha = 0.7f)
        )

        Spacer(Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = VerdeClaro)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Encara no tens cap rutina creada",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = GrisOscuro
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "Prem el botó inferior per crear la teva primera rutina i afegir exercicis personalitzats.",
                        fontSize = 14.sp,
                        color = GrisOscuro.copy(alpha = 0.8f)
                    )
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = onAfegirRutinaClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(24.dp),
            colors = ButtonDefaults.buttonColors(containerColor = VerdeDeporte)
        ) {
            Text(
                text = "Afegir rutina",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RoutineScreenPreview() {
    FitnessAppTheme {
        RoutineScreen()
    }
}