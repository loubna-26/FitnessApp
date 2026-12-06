package com.loubna.fitnessapp.ui.theme.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.loubna.fitnessapp.ui.theme.FitnessAppTheme
import com.loubna.fitnessapp.ui.theme.components.ExerciceItem
import com.loubna.fitnessapp.ViewModel.ExerciceViewModel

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

    LaunchedEffect(nearEnd, exerciseViewModel.exercises.size,
        exerciseViewModel.isLoading, exerciseViewModel.error) {
        if (nearEnd && !exerciseViewModel.isLoading && exerciseViewModel.error == null) {
            exerciseViewModel.loadMore()
        }
    }


    Column(
        modifier = Modifier.fillMaxSize(),
    ) {
        OutlinedTextField(
            label = { Text("Cerca") },
            value = cercaTmp,
            onValueChange = { cercaTmp = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )
        LazyColumn(state = listState, modifier = Modifier.fillMaxSize()) {
            items(
                items = exercises,
                key = { it.exerciseId }
            ) { exercise ->
                ExerciceItem(exercise)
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
