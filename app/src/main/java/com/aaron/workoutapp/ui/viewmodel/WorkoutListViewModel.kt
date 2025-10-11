package com.aaron.workoutapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.aaron.workoutapp.ui.data.ProfileData
import com.aaron.workoutapp.ui.data.WorkoutData
import com.aaron.workoutapp.ui.model.Profile
import com.aaron.workoutapp.ui.model.Workout
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow


class WorkoutListViewModel: ViewModel() {
    // Set stateflow
    private val _workouts  = MutableStateFlow<List<Workout>>(emptyList())

    // Get stateflow
    val workouts: StateFlow<List<Workout>> = _workouts

    init {
        loadWorkouts()
    }

    // Load all friends
    fun loadWorkouts() {
        _workouts.value = WorkoutData.workouts.toList()
    }

    // Add profile to friend list
    fun toggleWorkoutSelection(workout: Workout) {
        val currentWorkouts = _workouts.value.toMutableList()
        val index = currentWorkouts.indexOfFirst { it.id == workout.id }

        if (index == -1) return

        val current = currentWorkouts[index]
        val updated = current.copy(isSelected = !current.isSelected)

        currentWorkouts[index] = updated
        _workouts.value = currentWorkouts
    }
}