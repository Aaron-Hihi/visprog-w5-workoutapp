package com.aaron.workoutapp.ui.view

import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.aaron.workoutapp.ui.data.ProfileData
import com.aaron.workoutapp.ui.model.Profile
import com.aaron.workoutapp.ui.theme.WorkoutAppTheme
import com.aaron.workoutapp.ui.viewmodel.ProfileListViewModel

@Composable
fun ProfileList(
    profiles: List<Profile>,
    onAddFriend: (Profile) -> Unit = {},
    modifier: Modifier = Modifier
) {
    /* ==============================
    ========== VARIABLES ==========
    ============================== */

    /* ==============================
    ========== UI LAYOUT ==========
    ============================== */
    LazyRow(modifier = modifier) {
        items(
            items = profiles,
            key = { profile -> profile.id }
        ) { profile ->
            ProfileCard(
                profile = profile,
                onAddFriend = { onAddFriend(profile) }
            )
        }
    }
}

@Composable
@Preview(showSystemUi = false, showBackground = true)
fun ProfileListPreview() {
    WorkoutAppTheme {
        val profiles = ProfileData.friendProfiles
        ProfileList(profiles = profiles)
    }
}