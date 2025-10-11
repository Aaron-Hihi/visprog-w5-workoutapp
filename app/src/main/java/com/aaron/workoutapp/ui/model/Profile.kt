package com.aaron.workoutapp.ui.model

data class Profile (
    val name : String = "",
    val age: Int = 0,
    val height: Float = 0f,
    val weight: Float = 0f,
    val streakAmount: Int = 0,
    val friends: MutableList<Profile> = mutableListOf<Profile>(),
    val id: Int = -1,
    val isFriend: Boolean = false
) {
    // Add friends
    fun addFriend(friend: Profile) {
        friends.add(friend)
    }

    // Get friends amount
    fun friendAmount(): Int {
        return friends.size
    }
}