package com.loubna.fitnessapp.moldels

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface ExerciceDbApi {

    @GET("api/v1/exercises")
    fun getExercises(
        @Query("limit") limit: Int = 25,
        @Query("after") after: String? = null
    ): Call<ExerciceResponse>

}
