package com.example.nezal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.nezal.data.remote.RetrofitClient
import com.example.nezal.data.repository.ExerciseRepository
import com.example.nezal.ui.exercises.ExercisesScreen
import com.example.nezal.ui.exercises.ExercisesViewModel
import com.example.nezal.ui.exercises.ExercisesViewModelFactory
import com.example.nezal.ui.theme.NezalTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NezalTheme {   // لو اسم الـ Theme عندك مختلف، استخدم اللي اتولّد في مشروعك
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // بنبني السلسلة: Retrofit ← Repository ← ViewModel
                    val viewModel: ExercisesViewModel = viewModel(
                        factory = ExercisesViewModelFactory(
                            ExerciseRepository(RetrofitClient.api)
                        )
                    )
                    ExercisesScreen(
                        viewModel = viewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}