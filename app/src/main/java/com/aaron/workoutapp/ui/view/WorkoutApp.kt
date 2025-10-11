package com.aaron.workoutapp.ui.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.aaron.workoutapp.ui.theme.WorkoutAppTheme
import com.aaron.workoutapp.ui.viewmodel.ProfileListViewModel
import com.aaron.workoutapp.ui.viewmodel.WorkoutListViewModel

@Composable
fun WorkoutApp(
    profileViewModel: ProfileListViewModel = viewModel(),
    workoutViewModel: WorkoutListViewModel = viewModel()
) {
    /* ==============================
    ========== VARIABLES ==========
    ============================== */
    // View models
    val profiles = profileViewModel.profiles.collectAsState().value
    val workouts = workoutViewModel.workouts.collectAsState().value
    val mainProfile = profileViewModel.mainProfile.collectAsState().value

    // Scroll
    val scrollState = rememberScrollState()

    /* ==============================
    ========== UI LAYOUT ==========
    ============================== */
    Column (
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(top = 32.dp, start = 12.dp, end = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Title for profiles
        Text(
            text = "Profile",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground
        )

        // Main user profile
        MainProfileCard(profile = mainProfile)

        // Friend suggestion title
        Text(
            text = "Friend Suggestion",
            style = MaterialTheme.typography.titleMedium
        )

        // Friend suggestion list
        ProfileList(
            profiles = profiles,
            onAddFriend = { friend ->
                profileViewModel.addFriend(friend)
            }
        )

        // Workout list title
        Text(
            text = "Workout List",
            style = MaterialTheme.typography.titleMedium
        )

        WorkoutList(
            workouts = workouts,
            onAddWorkout = { workout ->
                workoutViewModel.toggleWorkoutSelection(workout)
            }
        )
    }
}


@Composable
@Preview(showSystemUi = true, showBackground = true)
fun GreetingPreview() {
    WorkoutAppTheme {
        WorkoutApp()
    }
}




/* ==============================
   =========== ENUMS ============
   ============================== */


/* ==============================
   ========= FUNCTIONS ==========
   ============================== */

