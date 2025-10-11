package com.aaron.workoutapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.aaron.workoutapp.ui.data.ProfileData
import com.aaron.workoutapp.ui.model.Profile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow


class ProfileListViewModel: ViewModel() {
    // Set stateflow
    private val _profiles  = MutableStateFlow<List<Profile>>(emptyList())
    private val _mainProfile = MutableStateFlow(ProfileData.myProfile)

    // Get stateflow
    val profiles: StateFlow<List<Profile>> = _profiles
    val mainProfile: StateFlow<Profile> = _mainProfile

    init {
        loadProfiles()
    }

    // Load all friends
    fun loadProfiles() {
        _profiles.value = ProfileData.friendProfiles.toList()
    }

    // Add profile to friend list
    fun addFriend(friend: Profile) {
        val currentFriends = _profiles.value.toMutableList()
        val index = currentFriends.indexOfFirst { it.id == friend.id }

        // If friend not found/exists, the return
        if (index == -1) return
        if (currentFriends[index].isFriend) return

        val updated = currentFriends[index].copy(isFriend = true)
        currentFriends[index] = updated

        _profiles.value = currentFriends

        val updatedMain = _mainProfile.value.copy(
            friends = (_mainProfile.value.friends.toMutableList() + updated).toMutableList()
        )
        _mainProfile.value = updatedMain
    }
}