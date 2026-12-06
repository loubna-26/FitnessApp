package com.loubna.fitnessapp.moldels

//El que retorna la API i ens interesa
data class Exercice(
    val exerciseId: String,
    val name: String,
    val gifUrl: String,
    val bodyParts: List<String>,
    val equipments: List<String>,
    val targetMuscles: List<String>,
    val instructions: List<String>
)
//Per la paginació
data class ExerciceMeta(
    val total: Int,
    val hasNextPage: Boolean,
    val nextCursor: String?
)
//El que realment retorna la API
data class ExerciceResponse(
    val success: Boolean,
    val meta: ExerciceMeta,
    val data: List<Exercice>
)