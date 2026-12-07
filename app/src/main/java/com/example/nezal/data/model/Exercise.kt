package com.example.nezal.data.model

import com.google.gson.annotations.SerializedName

// بتطابق الـ JSON اللي راجع من الـ API
data class Exercise(
    // أسماء الحقول في الـ API فيها underscore (exercise_id)،
    // وفي Kotlin الاصطلاح camelCase (exerciseId)،
    // فـ @SerializedName بتربط الاسمين ببعض
    @SerializedName("exercise_id") val exerciseId: String,
    val name: String,
    val category: String,
    val description: String,
    val difficulty: String,
    @SerializedName("duration_minutes") val durationMinutes: Int,
    @SerializedName("sport_id") val sportId: String
)