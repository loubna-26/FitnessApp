package com.loubna.fitnessapp.ui.theme.screen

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.loubna.fitnessapp.R
import com.loubna.fitnessapp.ui.theme.FitnessAppTheme
import com.loubna.fitnessapp.ui.theme.FondoPantalla
import com.loubna.fitnessapp.ui.theme.GrisOscuro
import com.loubna.fitnessapp.ui.theme.NaranjaEnergia
import com.loubna.fitnessapp.ui.theme.VerdeClaro
import com.loubna.fitnessapp.ui.theme.VerdeDeporte
import java.util.Calendar

@Composable
fun ProfileScreen(
    nom: String,
    email: String,
    dataNaixement: String,
    genere: String,
    alçada: Int,
    pes: Double,
    objectiu: String,
    nivellActivitat: String,
    editar: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoPantalla)
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Capçalera amb Títol i Botó d'Editar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Perfil",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = GrisOscuro
            )
            IconButton(onClick = editar) {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = "Editar perfil",
                    tint = VerdeDeporte,
                    modifier = Modifier.size(28.dp)
                )
            }
        }

        // Secció Foto de perfil, Nom i Correu
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(VerdeDeporte),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Foto de perfil",
                    modifier = Modifier.size(60.dp),
                    tint = FondoPantalla
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = nom,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = GrisOscuro
            )
            Text(
                text = email,
                fontSize = 15.sp,
                color = GrisOscuro.copy(alpha = 0.7f)
            )
        }

        // Targeta Dades Físiques amb icones
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = VerdeClaro)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Edat
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_calendar),
                        contentDescription = null,
                        tint = VerdeDeporte,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Edat",
                        fontSize = 12.sp,
                        color = GrisOscuro.copy(alpha = 0.7f)
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = calcularEdat(dataNaixement).toString(),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = GrisOscuro
                    )
                }

                // Gènere
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_gender),
                        contentDescription = null,
                        tint = VerdeDeporte,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Gènere",
                        fontSize = 12.sp,
                        color = GrisOscuro.copy(alpha = 0.7f)
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = genere,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = GrisOscuro
                    )
                }

                // Alçada
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_height),
                        contentDescription = null,
                        tint = VerdeDeporte,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Alçada",
                        fontSize = 12.sp,
                        color = GrisOscuro.copy(alpha = 0.7f)
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = "$alçada cm",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = GrisOscuro
                    )
                }

                // Pes
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_pes),
                        contentDescription = null,
                        tint = VerdeDeporte,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Pes",
                        fontSize = 12.sp,
                        color = GrisOscuro.copy(alpha = 0.7f)
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = "$pes kg",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = GrisOscuro
                    )
                }
            }
        }

        // Secció Objectius amb icona
        Text(
            text = "Objectius",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = GrisOscuro
        )
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = VerdeClaro)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_objectiu),
                    contentDescription = null,
                    tint = NaranjaEnergia,
                    modifier = Modifier.size(26.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = objectiu,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = GrisOscuro
                )
            }
        }

        // Secció Nivell d'activitat amb icona
        Text(
            text = "Nivell d'activitat",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = GrisOscuro
        )
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = VerdeClaro)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_activitat),
                    contentDescription = null,
                    tint = NaranjaEnergia,
                    modifier = Modifier.size(26.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = nivellActivitat,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = GrisOscuro
                )
            }
        }
    }
}

private fun calcularEdat(dataNaixement: String): Int {
    return try {
        val dateParts = dataNaixement.split("/")
        if (dateParts.size == 3) {
            val anyNaixement = dateParts[2].toInt()
            val mesNaixement = dateParts[1].toInt() - 1
            val diaNaixement = dateParts[0].toInt()
            val avui = Calendar.getInstance()

            var edat = avui.get(Calendar.YEAR) - anyNaixement
            if (avui.get(Calendar.MONTH) < mesNaixement || (avui.get(Calendar.MONTH) == mesNaixement && avui.get(Calendar.DAY_OF_MONTH) < diaNaixement)) {
                edat--
            }
            if (edat < 0) 0 else edat
        } else {
            25
        }
    } catch (_: Exception) {
        25
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    FitnessAppTheme {
        ProfileScreen(
            nom = "Laia Soler",
            email = "laia.soler@gmail.com",
            dataNaixement = "16/10/1999",
            genere = "Femení",
            pes = 55.5,
            alçada = 160,
            objectiu = "Guanyar massa muscular",
            nivellActivitat = "Moderat",
            editar = {}
        )
    }
}