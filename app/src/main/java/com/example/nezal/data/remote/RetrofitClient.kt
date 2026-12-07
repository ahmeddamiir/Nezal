package com.example.nezal.data.remote

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// object = نسخة واحدة بس (Singleton) في التطبيق كله
object RetrofitClient {

    // 10.0.2.2 = الجهاز من جوه الـ emulator
    // لازم ينتهي بـ "/"
    private const val BASE_URL = "http://10.0.2.2:3000/"

    // بيطبع كل request و response في Logcat
    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(logging)
        .build()

    // by lazy = بيتعمل أول مرة نستخدمه بس، مش وقت تشغيل التطبيق
    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create()) // JSON ← data class
            .build()
            .create(ApiService::class.java)
    }
}