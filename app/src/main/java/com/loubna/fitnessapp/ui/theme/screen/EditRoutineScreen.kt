package com.loubna.fitnessapp.ui.theme.screen

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.google.firebase.firestore.FirebaseFirestore
import com.loubna.fitnessapp.ViewModel.ExerciceViewModel
import com.loubna.fitnessapp.moldels.Exercice
import com.loubna.fitnessapp.moldels.RoutineExercice
import com.loubna.fitnessapp.ui.theme.FitnessAppTheme
import com.loubna.fitnessapp.ui.theme.FondoPantalla
import com.loubna.fitnessapp.ui.theme.GrisOscuro
import com.loubna.fitnessapp.ui.theme.TarjetaLavanda
import com.loubna.fitnessapp.ui.theme.VerdeDeporte

@Composable
fun EditRoutineScreen(
    viewModel: ExerciceViewModel = viewModel(),
    onBack: () -> Unit = {},
    onRoutineSaved: () -> Unit = {}
) {
    val context = LocalContext.current
    var nomRutina by remember { mutableStateOf("") }
    val routineExercicesList = remember { mutableStateListOf<Pair<Exercice, RoutineExercice>>() }

    var cercaTmp by remember { mutableStateOf("") }
    val exercises = viewModel.exercises.filter { it.name.contains(cercaTmp, ignoreCase = true) }
    val isLoading = viewModel.isLoading
    val error = viewModel.error

    // Estat pel diàleg d'afegir exercici
    var selectedExerciceForDialog by remember { mutableStateOf<Exercice?>(null) }
    var repsInput by remember { mutableStateOf("10") }
    var weightInput by remember { mutableStateOf("20.0") }
    var restInput by remember { mutableStateOf("60") }

    var isSaving by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoPantalla)
            .padding(16.dp)
    ) {
        // Capçalera amb botó enrere
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Tornar",
                    tint = GrisOscuro
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Crear Nova Rutina",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = GrisOscuro
            )
        }

        Spacer(Modifier.height(12.dp))

        // Nom de la rutina
        OutlinedTextField(
            value = nomRutina,
            onValueChange = { nomRutina = it },
            label = { Text("Nom de la rutina") },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        // Secció dels exercicis afegits a la rutina
        if (routineExercicesList.isNotEmpty()) {
            Text(
                text = "Exercicis de la rutina (${routineExercicesList.size}):",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = GrisOscuro
            )
            Spacer(Modifier.height(8.dp))

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                itemsIndexed(routineExercicesList) { index, pair ->
                    val (ex, rEx) = pair
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = ex.name,
                                    fontWeight = FontWeight.Bold,
                                    color = GrisOscuro
                                )
                                Text(
                                    text = "Sèries/Reps: ${rEx.reps} | Pes: ${rEx.weight} kg | Descans: ${rEx.rest}s",
                                    fontSize = 13.sp,
                                    color = GrisOscuro.copy(alpha = 0.8f)
                                )
                            }
                            IconButton(onClick = { routineExercicesList.removeAt(index) }) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Eliminar exercici",
                                    tint = MaterialTheme.colorScheme.error
                                )
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))
        }

        // Catàleg d'exercicis per afegir
        Text(
            text = "Catàleg d'exercicis",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = GrisOscuro
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = cercaTmp,
            onValueChange = { cercaTmp = it },
            label = { Text("Cerca exercici") },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        // Llista d'exercicis igual que ExerciceScreen però amb botó d'afegir
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(bottom = 12.dp)
        ) {
            itemsIndexed(
                items = exercises,
                key = { index, exercise -> "${exercise.exerciseId}_$index" }
            ) { _, exercise ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = TarjetaLavanda)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color.White,
                            modifier = Modifier.size(70.dp)
                        ) {
                            AsyncImage(
                                model = exercise.gifUrl,
                                contentDescription = exercise.name,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(4.dp),
                                contentScale = ContentScale.Fit
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = exercise.name,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = GrisOscuro
                            )

                            if (exercise.bodyParts.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = exercise.bodyParts.joinToString(", "),
                                    fontSize = 12.sp,
                                    color = GrisOscuro.copy(alpha = 0.7f)
                                )
                            }
                        }

                        Button(
                            onClick = {
                                selectedExerciceForDialog = exercise
                                repsInput = "10"
                                weightInput = "20.0"
                                restInput = "60"
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = VerdeDeporte),
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Afegir", color = Color.White, fontSize = 13.sp)
                        }
                    }
                }
            }

            if (isLoading) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = VerdeDeporte)
                    }
                }
            }

            if (error != null) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = error,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        Button(
                            onClick = { viewModel.loadExercises() },
                            colors = ButtonDefaults.buttonColors(containerColor = VerdeDeporte)
                        ) {
                            Text("Tornar a provar", color = Color.White)
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(12.dp))

        // Botó a la part inferior per guardar la rutina a Firebase Firestore
        Button(
            onClick = {
                if (nomRutina.isBlank()) {
                    Toast.makeText(context, "Escriu un nom per a la rutina", Toast.LENGTH_SHORT).show()
                    return@Button
                }
                if (routineExercicesList.isEmpty()) {
                    Toast.makeText(context, "Afegeix almenys un exercici", Toast.LENGTH_SHORT).show()
                    return@Button
                }

                isSaving = true
                val db = FirebaseFirestore.getInstance()
                val routineId = db.collection("routines").document().id
                val routineData = hashMapOf(
                    "id" to routineId,
                    "name" to nomRutina,
                    "exercices" to routineExercicesList.map { (_, rEx) ->
                        hashMapOf(
                            "exerciceId" to rEx.exerciceId,
                            "reps" to rEx.reps,
                            "weight" to rEx.weight,
                            "rest" to rEx.rest
                        )
                    },
                    "timestamp" to System.currentTimeMillis()
                )

                db.collection("routines").document(routineId)
                    .set(routineData)
                    .addOnSuccessListener {
                        isSaving = false
                        Toast.makeText(context, "Rutina guardada correctament!", Toast.LENGTH_SHORT).show()
                        onRoutineSaved()
                    }
                    .addOnFailureListener { e ->
                        isSaving = false
                        Toast.makeText(context, "Error en guardar: ${e.message}", Toast.LENGTH_LONG).show()
                    }
            },
            enabled = !isSaving,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(24.dp),
            colors = ButtonDefaults.buttonColors(containerColor = VerdeDeporte)
        ) {
            if (isSaving) {
                CircularProgressIndicator(
                    color = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            } else {
                Text(
                    text = "Guardar la rutina ",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }

    // Diàleg per introduir els camps de RoutineExercice
    val selectedEx = selectedExerciceForDialog
    if (selectedEx != null) {
        AlertDialog(
            onDismissRequest = { selectedExerciceForDialog = null },
            title = { Text(text = "Afegir ${selectedEx.name}") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = repsInput,
                        onValueChange = { repsInput = it },
                        label = { Text("Repeticions (reps)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = weightInput,
                        onValueChange = { weightInput = it },
                        label = { Text("Pes (kg)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = restInput,
                        onValueChange = { restInput = it },
                        label = { Text("Descans (segons)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val reps = repsInput.toIntOrNull() ?: 10
                        val weight = weightInput.replace(',', '.').toDoubleOrNull() ?: 0.0
                        val rest = restInput.toIntOrNull() ?: 60

                        val routineEx = RoutineExercice(
                            exerciceId = selectedEx.exerciseId,
                            reps = reps,
                            weight = weight,
                            rest = rest
                        )

                        routineExercicesList.add(Pair(selectedEx, routineEx))
                        selectedExerciceForDialog = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = VerdeDeporte)
                ) {
                    Text("Afegir", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { selectedExerciceForDialog = null }) {
                    Text("Cancel·lar")
                }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun EditRoutineScreenPreview() {
    FitnessAppTheme {
        EditRoutineScreen()
    }
}