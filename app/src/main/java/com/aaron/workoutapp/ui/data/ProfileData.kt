package com.aaron.workoutapp.ui.data

import com.aaron.workoutapp.ui.model.Profile

object ProfileData {
    val myProfile = Profile (
        name = "Aaron H.",
        age = 21,
        height = 190f,
        weight = 80f,
        streakAmount = 14,
        id = 0
    )
    val friendProfiles: MutableList<Profile> = mutableListOf(
        Profile(
            name = "Evan M.",
            age = 29,
            height = 170f,
            weight = 60f,
            id = 1
        ),

        Profile(
            name = "Tanjung D.",
            age = 21,
            height = 170f,
            weight = 60f,
            id = 2
        ),

        Profile(
            name = "RudiTak",
            age = 18,
            height = 170f,
            weight = 60f,
            id = 3
        ),

        Profile(
            name = "Jermy E.",
            age = 12,
            height = 90f,
            weight = 350f,
            id = 4
        )
    )

    fun loadMyProfile(): Profile {
        return myProfile
    }

    fun loadFriendsSuggestion(): List<Profile> {
        return friendProfiles
    }
}