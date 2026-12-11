package com.loubna.fitnessapp

import android.annotation.SuppressLint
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
import com.google.firebase.auth.FirebaseAuth
import com.loubna.fitnessapp.ViewModel.ExerciceViewModel
import com.loubna.fitnessapp.ViewModel.RoutineViewModel
import com.loubna.fitnessapp.ui.theme.FitnessAppTheme
import com.loubna.fitnessapp.ui.theme.screen.EditProfileScreen
import com.loubna.fitnessapp.ui.theme.screen.EditRoutineScreen
import com.loubna.fitnessapp.ui.theme.screen.ExerciceScreen
import com.loubna.fitnessapp.ui.theme.screen.ProfileScreen
import com.loubna.fitnessapp.ui.theme.screen.RoutineScreen
import com.loubna.fitnessapp.ui.theme.screen.WeightTrackingScreen
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : ComponentActivity() {
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val TAG = "MainActivity"

        auth = FirebaseAuth.getInstance()
        auth.signInAnonymously()
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    Log.d(TAG, "signInAnonymously:success")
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

enum class Screen(val label: String, val icon: ImageVector) {
    PROFILE("Perfil", Icons.Default.Person),
    WEIGHT_TRACKING("Pes", Icons.Default.MonitorWeight),
    EXERCISE("Exercicis", Icons.Default.FitnessCenter),
    ROUTINE("Rutina", Icons.Default.EditCalendar)
}

@SuppressLint("ViewModelConstructorInComposable")
@Composable
fun FitnessApp() {
    var currentScreen by remember { mutableStateOf(Screen.PROFILE) }

    var nom: String by remember { mutableStateOf("Laia Soler") }
    var email: String by remember { mutableStateOf("laia.soler@exemple.com") }
    var dataNaixement: Long by remember { mutableStateOf(915148800000L) }
    var genere: String by remember { mutableStateOf("Dona") }
    var alçada: Int by remember { mutableStateOf(170) }
    var pes: Double by remember { mutableStateOf(60.0) }
    var pesObjectiu: Double by remember { mutableStateOf(60.0) }
    var objectiu: String by remember { mutableStateOf("Guanyar massa muscular") }
    var nivellActivitat: String by remember { mutableStateOf("Moderat") }
    var editant: Boolean by remember { mutableStateOf(false) }
    var editantRutina: Boolean by remember { mutableStateOf(false) }

    val routineViewModel: RoutineViewModel = viewModel()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            if (!(currentScreen == Screen.ROUTINE && editantRutina)) {
                NavigationBar {
                    Screen.entries.forEach { screen ->
                        NavigationBarItem(
                            selected = currentScreen == screen,
                            onClick = {
                                editantRutina = false
                                currentScreen = screen
                            },
                            icon = { Icon(screen.icon, contentDescription = screen.label) },
                            label = { Text(screen.label) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (currentScreen) {
                Screen.PROFILE -> {
                    val dataStr = try {
                        val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.US)
                        sdf.format(Date(dataNaixement))
                    } catch (_: Exception) {
                        "16/10/1999"
                    }

                    if (editant) {
                        EditProfileScreen(
                            nom = nom,
                            email = email,
                            dataNaixement = dataStr,
                            genere = genere,
                            pes = pes,
                            alcada = alçada,
                            objectiu = objectiu,
                            nivellActivitat = nivellActivitat,
                            guardar = { nouNom, nouEmail, novaData, nouGenere, novaAlcada, nouPes, nouObjectiu, nouNivell ->
                                nom = nouNom
                                email = nouEmail
                                genere = nouGenere
                                alçada = novaAlcada
                                pes = nouPes
                                objectiu = nouObjectiu
                                nivellActivitat = nouNivell
                                editant = false
                            }
                        )
                    } else {
                        ProfileScreen(
                            nom = nom,
                            email = email,
                            dataNaixement = dataStr,
                            genere = genere,
                            alcada = alçada,
                            pes = pes,
                            objectiu = objectiu,
                            nivellActivitat = nivellActivitat,
                            editar = { editant = true }
                        )
                    }
                }
                Screen.WEIGHT_TRACKING -> {
                    WeightTrackingScreen(
                        pesActual = pes,
                        pesObjectiu = pesObjectiu,
                        alcada = alçada
                    )
                }
                Screen.EXERCISE -> {
                    ExerciceScreen()
                }
                Screen.ROUTINE -> {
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
fun GreetingPreview() {
    FitnessAppTheme {
        FitnessApp()
    }
}
