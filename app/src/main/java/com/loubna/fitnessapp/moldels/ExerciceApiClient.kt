package com.loubna.fitnessapp.moldels

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ExerciceApiClient {

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://oss.exercisedb.dev/")
        .addConverterFactory(
            GsonConverterFactory.create()
        )
        .build()

    val service: ExerciceDbApi =
        retrofit.create(ExerciceDbApi::class.java)
}
