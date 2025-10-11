package com.aaron.workoutapp.ui.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.aaron.workoutapp.ui.data.ProfileData
import com.aaron.workoutapp.ui.data.WorkoutData
import com.aaron.workoutapp.ui.model.Profile
import com.aaron.workoutapp.ui.model.Workout
import com.aaron.workoutapp.ui.theme.WorkoutAppTheme
import com.aaron.workoutapp.ui.viewmodel.ProfileListViewModel

@Composable
fun WorkoutList(
    workouts: List<Workout>,
    onAddWorkout: (Workout) -> Unit = {},
    modifier: Modifier = Modifier
) {
    /* ==============================
    ========== VARIABLES ==========
    ============================== */

    /* ==============================
    ========== UI LAYOUT ==========
    ============================== */
    Column (
        modifier = modifier
    ) {
        workouts.forEach { workout ->
            WorkoutCard(
                workout = workout,
                onAddWorkout = { onAddWorkout(workout) }
            )
        }
    }
}

@Composable
@Preview(showSystemUi = false, showBackground = true)
fun WorkoutListPreview() {
    WorkoutAppTheme {
        val workouts = WorkoutData.workouts
        WorkoutList(workouts = workouts)
    }
}