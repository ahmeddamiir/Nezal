package com.example.nezal.ui.exercises

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.nezal.data.model.Exercise
import com.example.nezal.data.repository.ExerciseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// كل اللي الشاشة محتاجة تعرضه في object واحد (زي ما الدكتور عمل في TaskUiState)
data class ExercisesUiState(
    val exercises: List<Exercise> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

class ExercisesViewModel(
    private val repository: ExerciseRepository
) : ViewModel() {

    // private + قابل للتعديل: جوه الـ ViewModel بس
    private val _uiState = MutableStateFlow(ExercisesUiState())
    // public + read-only: الشاشة بتقرا بس ومتعدّلش
    val uiState: StateFlow<ExercisesUiState> = _uiState.asStateFlow()

    // init بيشتغل أول ما الـ ViewModel يتعمل، فالتحميل يبدأ لوحده
    init {
        loadExercises()
    }

    fun loadExercises() {
        // viewModelScope: الـ coroutine بتتلغي لو الـ ViewModel اتمسح
        viewModelScope.launch {
            // 1) Loading
            _uiState.update { it.copy(isLoading = true, error = null) }
            try {
                // 2) Success
                val list = repository.getExercises()
                _uiState.update { it.copy(exercises = list, isLoading = false) }
            } catch (e: Exception) {
                // 3) Error (الـ API واقف، مفيش نت، ...)
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = "Couldn't load exercises. Is the API running?"
                    )
                }
            }
        }
    }
}

// الـ ViewModel بياخد Repository في الـ constructor، فلازم Factory يعرف يعمله
class ExercisesViewModelFactory(
    private val repository: ExerciseRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ExercisesViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ExercisesViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}