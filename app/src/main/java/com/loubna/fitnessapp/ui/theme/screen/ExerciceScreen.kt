package com.loubna.fitnessapp.ui.theme.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.loubna.fitnessapp.ViewModel.ExerciceViewModel
import com.loubna.fitnessapp.ui.theme.FitnessAppTheme
import com.loubna.fitnessapp.ui.theme.FondoPantalla
import com.loubna.fitnessapp.ui.theme.GrisOscuro
import com.loubna.fitnessapp.ui.theme.VerdeDeporte
import com.loubna.fitnessapp.ui.theme.components.ExerciceItem

@Composable
fun ExerciceScreen(exerciseViewModel: ExerciceViewModel = viewModel()) {
    var cercaTmp by remember { mutableStateOf("") }
    val exercises = exerciseViewModel.exercises.filter {
        it.name.contains(cercaTmp, ignoreCase = true)
    }
    val listState = rememberLazyListState()
    val nearEnd by remember(listState, exerciseViewModel) {
        derivedStateOf {
            val last = listState.layoutInfo.visibleItemsInfo
                .lastOrNull()?.index ?: -1
            val total = exerciseViewModel.exercises.size
            total > 0 && last >= 0 && last >= total - 6
        }
    }

    LaunchedEffect(nearEnd, exerciseViewModel.exercises.size, exerciseViewModel.isLoading, exerciseViewModel.error) {
        if (nearEnd && !exerciseViewModel.isLoading && exerciseViewModel.error == null) {
            exerciseViewModel.loadMore()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoPantalla)
            .padding(16.dp)
    ) {
        Text(
            text = "Exercicis",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = GrisOscuro
        )

        Spacer(Modifier.height(4.dp))

        Text(
            text = "Catàleg d'exercicis d'entrenament",
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            color = GrisOscuro.copy(alpha = 0.7f)
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            label = { Text("Cerca exercici") },
            value = cercaTmp,
            onValueChange = { cercaTmp = it },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        LazyColumn(
            state = listState,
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
                ExerciceItem(exercise)
            }

            if (exerciseViewModel.isLoading) {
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

            if (exerciseViewModel.error != null) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = exerciseViewModel.error ?: "Error desconegut",
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        Button(
                            onClick = { exerciseViewModel.loadExercises() },
                            colors = ButtonDefaults.buttonColors(containerColor = VerdeDeporte)
                        ) {
                            Text("Tornar a provar", color = Color.White)
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ExercisesScreenPreview() {
    FitnessAppTheme {
        ExerciceScreen()
    }
}