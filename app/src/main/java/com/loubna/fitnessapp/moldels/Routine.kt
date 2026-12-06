package com.loubna.fitnessapp.moldels

data class Routine(
    val id: String = "",
    val name: String = "",
    val exercices: List<RoutineExercice> = emptyList(),
    val timestamp: Long = System.currentTimeMillis()
)
