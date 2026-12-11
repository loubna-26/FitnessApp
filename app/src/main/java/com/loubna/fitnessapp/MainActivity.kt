package com.loubna.fitnessapp

import android.annotation.SuppressLint
import android.content.ContentValues.TAG
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EditCalendar
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.MonitorWeight
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.loubna.fitnessapp.ViewModel.RoutineViewModel
import com.loubna.fitnessapp.ui.theme.FitnessAppTheme
import com.loubna.fitnessapp.ui.theme.screen.EditProfileScreen
import com.loubna.fitnessapp.ui.theme.screen.EditRoutineScreen
import com.loubna.fitnessapp.ui.theme.screen.ExerciceScreen
import com.loubna.fitnessapp.ui.theme.screen.ProfileScreen
import com.loubna.fitnessapp.ui.theme.screen.RoutineScreen
import com.loubna.fitnessapp.ui.theme.screen.WeightTrackingScreen

enum class AppScreen(val title: String, val icon: ImageVector) {
    PROFILE("Profile", Icons.Default.Person),
    PES("Pes", Icons.Default.MonitorWeight),
    EXERCICE("Exercise",Icons.Default.FitnessCenter),
    RUTINE("Rutine", Icons.Default.EditCalendar)
}

class MainActivity : ComponentActivity() {
    private lateinit var auth: FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val TAG = "MainActivity"

        auth = Firebase.auth
        auth.signInAnonymously()
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    Log.d(TAG, "signInAnonymously:success")
                    val user = auth.currentUser
                } else {
                    Log.w(TAG, "signInAnonymously:failure", task.exception)
                    Toast.makeText(
                        baseContext,
                        "Authentication failed.",
                        Toast.LENGTH_SHORT,
                    ).show()
                }
            }
        setContent {
            FitnessAppTheme {
                FitnessApp()
            }
        }
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Composable
fun FitnessApp() {
    var nom: String by remember { mutableStateOf("Laia Soler") }
    var email: String by remember { mutableStateOf("Laia.Soler@gmail.com") }
    var dataNaixement: String by remember { mutableStateOf("16/10/1999") }
    var genere: String by remember { mutableStateOf("Dona") }
    var alcada: Int by remember { mutableStateOf(160) }
    var pes: Double by remember { mutableStateOf(55.5) }
    var objectiu: String by remember { mutableStateOf("Guanyar massa muscular") }
    var nivellActivitat: String by remember { mutableStateOf("Moderat") }
    var editar: Boolean by remember { mutableStateOf(false) }
    var editantRutina: Boolean by remember { mutableStateOf(false) }

    var currentScreen by remember { mutableStateOf(AppScreen.PROFILE) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            if (!(currentScreen == AppScreen.RUTINE && editantRutina)) {
                NavigationBar {
                    AppScreen.entries.forEach { screen ->
                        NavigationBarItem(
                            selected = currentScreen == screen,
                            onClick = {
                                editantRutina = false
                                currentScreen = screen
                            },
                            icon = { Icon(screen.icon, contentDescription = screen.title) },
                            label = { Text(screen.title) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            when (currentScreen) {
                AppScreen.PROFILE -> {
                    if (editar) {
                        EditProfileScreen(
                            nom = nom,
                            email = email,
                            dataNaixement = dataNaixement,
                            genere = genere,
                            pes = pes,
                            alcada = alcada,
                            objectiu = objectiu,
                            nivellActivitat = nivellActivitat,
                            guardar = { nouNom, nouEmail, novaData, nouGenere, novaAlcada, nouPes, nouObjectiu, nouNivell ->
                                nom = nouNom
                                email = nouEmail
                                dataNaixement = novaData
                                genere = nouGenere
                                alcada = novaAlcada
                                pes = nouPes
                                objectiu = nouObjectiu
                                nivellActivitat = nouNivell
                                editar = false
                            }
                        )
                    } else {
                        ProfileScreen(
                            nom = nom,
                            email = email,
                            dataNaixement = dataNaixement,
                            genere = genere,
                            alcada = alcada,
                            pes = pes,
                            objectiu = objectiu,
                            nivellActivitat = nivellActivitat,
                            editar = { editar = true }
                        )
                    }
                }
                AppScreen.PES -> {
                    WeightTrackingScreen(
                        pesActual = pes,
                        pesObjectiu = 50.0,
                        alcada = alcada
                    )
                }
                AppScreen.EXERCICE -> {
                    ExerciceScreen()
                }
                AppScreen.RUTINE -> {
                    val routineViewModel: RoutineViewModel = viewModel()
                    if (editantRutina) {
                        EditRoutineScreen(
                            routineViewModel = routineViewModel,
                            onBack = { editantRutina = false },
                            onRoutineSaved = { editantRutina = false }
                        )
                    } else {
                        RoutineScreen(
                            routineViewModel = routineViewModel,
                            onAfegirRutinaClick = { editantRutina = true }
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FitnessAppPreview() {
    FitnessAppTheme {
        FitnessApp()
    }
}