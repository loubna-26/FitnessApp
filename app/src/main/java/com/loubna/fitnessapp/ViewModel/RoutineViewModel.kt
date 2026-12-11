package com.loubna.fitnessapp.ViewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

import com.loubna.fitnessapp.moldels.Routine
import com.loubna.fitnessapp.moldels.RoutineExercice

class RoutineViewModel : ViewModel() {

    // Referencia a Firebase
    private val database = FirebaseDatabase.getInstance(
        "https://fitnessapp-19402-default-rtdb.europe-west1.firebasedatabase.app"
    )

    private val auth = FirebaseAuth.getInstance()

    // Lista de rutinas
    var routines by mutableStateOf<List<Routine>>(emptyList())
        private set

    // Estado de carga
    var isLoading by mutableStateOf(false)
        private set

    // Estado de guardado
    var isSaving by mutableStateOf(false)
        private set

    private var routineListener: ValueEventListener? = null
    private var routinesReference = database.reference

    private val authListener = FirebaseAuth.AuthStateListener { firebaseAuth ->

        val user = firebaseAuth.currentUser

        if (user != null) {
            loadRoutines()
        } else {
            removeRoutineListener()
            routines = emptyList()
        }
    }

    init {
        auth.addAuthStateListener(authListener)
    }

    // Recuperar rutinas de Firebase
    fun loadRoutines() {

        val userId = auth.currentUser?.uid ?: return

        removeRoutineListener()

        isLoading = true

        routinesReference = database.reference
            .child("routines")
            .child(userId)

        routineListener = object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {

                val result = mutableListOf<Routine>()

                for (routineSnapshot in snapshot.children) {

                    val exercices = routineSnapshot
                        .child("exercices")
                        .children
                        .map { exerciceSnapshot ->

                            RoutineExercice(
                                exerciceId = exerciceSnapshot
                                    .child("exerciceId")
                                    .getValue(String::class.java) ?: "",

                                reps = exerciceSnapshot
                                    .child("reps")
                                    .getValue(Int::class.java) ?: 0,

                                weight = exerciceSnapshot
                                    .child("weight")
                                    .getValue(Double::class.java) ?: 0.0,

                                rest = exerciceSnapshot
                                    .child("rest")
                                    .getValue(Int::class.java) ?: 0
                            )
                        }

                    result.add(
                        Routine(
                            id = routineSnapshot.key ?: "",
                            name = routineSnapshot.child("name")
                                .getValue(String::class.java) ?: "",
                            exercices = exercices,
                            timestamp = routineSnapshot.child("timestamp")
                                .getValue(Long::class.java) ?: 0L
                        )
                    )
                }

                routines = result.sortedByDescending { it.timestamp }
                isLoading = false
            }

            override fun onCancelled(error: DatabaseError) {
                isLoading = false
            }
        }

        routinesReference.addValueEventListener(routineListener!!)
    }

    // Guardar una rutina
    fun saveRoutine(
        name: String,
        exercices: List<RoutineExercice>,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {

        val userId = auth.currentUser?.uid

        if (userId == null) {
            onError("No hay ningún usuario autenticado")
            return
        }

        isSaving = true

        val routineId = database.reference
            .child("routines")
            .child(userId)
            .push()
            .key

        if (routineId == null) {
            isSaving = false
            onError("No se pudo generar el ID de la rutina")
            return
        }

        val routineData = mapOf(
            "name" to name,
            "timestamp" to System.currentTimeMillis(),
            "exercices" to exercices.map { exercice ->
                mapOf(
                    "exerciceId" to exercice.exerciceId,
                    "reps" to exercice.reps,
                    "weight" to exercice.weight,
                    "rest" to exercice.rest
                )
            }
        )

        database.reference
            .child("routines")
            .child(userId)
            .child(routineId)
            .setValue(routineData)
            .addOnSuccessListener {
                isSaving = false
                onSuccess()
            }
            .addOnFailureListener { error ->
                isSaving = false
                onError(error.message ?: "Error al guardar la rutina")
            }
    }

    // Eliminar una rutina
    fun deleteRoutine(routineId: String) {

        val userId = auth.currentUser?.uid ?: return

        database.reference
            .child("routines")
            .child(userId)
            .child(routineId)
            .removeValue()
    }

    // Eliminar el listener
    private fun removeRoutineListener() {
        routineListener?.let {
            routinesReference.removeEventListener(it)
        }

        routineListener = null
    }

    override fun onCleared() {
        super.onCleared()

        removeRoutineListener()
        auth.removeAuthStateListener(authListener)
    }
}