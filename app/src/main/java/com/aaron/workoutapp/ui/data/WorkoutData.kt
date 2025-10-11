package com.aaron.workoutapp.ui.data

import androidx.compose.material.icons.Icons
import com.aaron.workoutapp.ui.model.Workout

object WorkoutData {
    val workouts: List<Workout> = listOf(
        Workout(
            name = "Morning Yoga",
            category = "Flexibility",
            iconName = "yoga",
            id = 0
        ),

        Workout(
            name = "Cardio Blast",
            category = "Cardio",
            iconName = "run",
            id = 1
        ),

        Workout(
            name = "Strength Training",
            category = "Strength",
            iconName = "lifting",
            id = 2
        ),

        Workout(
            name = "Evening Run",
            category = "Cardio",
            iconName = "run",
            id = 3
        ),
    )
}