package com.example.nezal.data.repository

import com.example.nezal.data.model.Exercise
import com.example.nezal.data.remote.ApiService

// الـ ViewModel مش بيعرف مصدر البيانات (API ولا Room)، بيكلّم الـ Repository بس
class ExerciseRepository(private val api: ApiService) {

    suspend fun getExercises(): List<Exercise> = api.getExercises()
}