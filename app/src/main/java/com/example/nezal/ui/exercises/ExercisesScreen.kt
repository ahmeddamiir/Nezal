package com.example.nezal.ui.exercises

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.nezal.data.model.Exercise

@Composable
fun ExercisesScreen(
    viewModel: ExercisesViewModel,
    modifier: Modifier = Modifier
) {
    // بيحوّل الـ StateFlow لـ State: أي تغيير فيه = الشاشة تتعاد رسمها لوحدها
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val error = state.error

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Exercises",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        // الشاشة بتعرض واحدة بس من 4 حالات حسب الـ state
        when {
            state.isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            error != null -> {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = error)
                    Spacer(modifier = Modifier.height(12.dp))
                    // الزرار بينادي دالة في الـ ViewModel، الشاشة مش بتحمّل بنفسها
                    Button(onClick = { viewModel.loadExercises() }) {
                        Text("Retry")
                    }
                }
            }

            state.exercises.isEmpty() -> {
                Text("No exercises found.")
            }

            else -> {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(
                        items = state.exercises,
                        key = { it.exerciseId } // نفس اللي الدكتور عمله مع task.id
                    ) { exercise ->
                        ExerciseItem(exercise)
                    }
                }
            }
        }
    }
}

@Composable
fun ExerciseItem(exercise: Exercise) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = exercise.name,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "${exercise.category} · ${exercise.difficulty}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "${exercise.durationMinutes} min",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}