package com.aaron.workoutapp.ui.model

import com.aaron.workoutapp.R

data class Workout (
    val name : String = "",
    val category: String = "",
    val iconName : String = "",
    val isSelected : Boolean = false,
    val id : Int = -1
)

val Workout.iconRes: Int
    get() = when (iconName) {
        "run" -> R.drawable.run
        "yoga" -> R.drawable.yoga
        "lifting" -> R.drawable.lifting
        else -> R.drawable.run
    }
