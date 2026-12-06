package com.loubna.fitnessapp.ViewModel


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.loubna.fitnessapp.moldels.Exercice
import com.loubna.fitnessapp.moldels.ExerciceApiClient
import com.loubna.fitnessapp.moldels.ExerciceResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ExerciceViewModel : ViewModel() {

    var exercises: List<Exercice> by mutableStateOf<List<Exercice>>(
        emptyList()
    )
        private set

    var isLoading by mutableStateOf(false)
        private set

    var error by mutableStateOf<String?>(null)
        private set

    var hasNextPage by mutableStateOf(false)
        private set

    private var nextCursor: String? = null
    private var currentCall: Call<ExerciceResponse>? = null

    init {
        loadExercises()
    }

    // Demana la primera pàgina
    fun loadExercises() {
        nextCursor = null
        hasNextPage = false
        exercises = emptyList()
        requestExercises(null)
    }

    // Demana la pàgina següent
    fun loadMore() {
        if (isLoading || !hasNextPage) return

        val cursor = nextCursor ?: return
        requestExercises(cursor)
    }

    private fun requestExercises(cursor: String?) {

        if (isLoading) return

        isLoading = true
        error = null

        val call = ExerciceApiClient.service
            .getExercises(after = cursor)

        currentCall = call

        call.enqueue(object : Callback<ExerciceResponse> {

            override fun onResponse(
                call: Call<ExerciceResponse>,
                response: Response<ExerciceResponse>
            ) {
                if (call !== currentCall) return

                isLoading = false
                currentCall = null

                val body = response.body()

                if (response.isSuccessful && body != null && body.success) {

                    val data = body.data
                    exercises = (if (cursor == null) {
                        data
                    } else {
                        exercises.plus(data)
                    }) as List<Exercice>

                    nextCursor = body.meta.nextCursor

                    hasNextPage =
                        body.meta.hasNextPage &&
                                nextCursor != null

                } else {
                    error = "Error HTTP: ${response.code()}"
                }
            }

            override fun onFailure(
                call: Call<ExerciceResponse>,
                t: Throwable
            ) {
                if (call !== currentCall) return

                isLoading = false
                currentCall = null

                if (!call.isCanceled) {
                    error = "Error de connexió: ${t.message}"
                }
            }
        })
    }

    override fun onCleared() {
        currentCall?.cancel()
        currentCall = null
        super.onCleared()
    }
}

