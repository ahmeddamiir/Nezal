package com.example.nezal.data.remote

import com.example.nezal.data.model.Exercise
import retrofit2.http.GET

// Interface بس: Retrofit هو اللي بيولّد الكود الحقيقي
interface ApiService {

    // GET http://localhost:3000/exercises
    // suspend = الدالة بتشتغل في الخلفية ومتجمّدش الشاشة (coroutine)
    @GET("exercises")
    suspend fun getExercises(): List<Exercise>
}