package com.aaron.workoutapp.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.aaron.workoutapp.ui.data.ProfileData
import com.aaron.workoutapp.ui.model.Profile
import com.aaron.workoutapp.ui.theme.WorkoutAppTheme
import com.aaron.workoutapp.ui.theme.lightBlue
import com.aaron.workoutapp.ui.theme.lightBlue2
import com.aaron.workoutapp.ui.theme.lightBlue3

@Composable
fun ProfileCard(profile: Profile,
                modifier: Modifier = Modifier,
                onAddFriend: () -> Unit = {},
                )
{

    /* ==============================
    ========== VARIABLES ==========
    ============================== */

    /* ==============================
    ========== UI LAYOUT ==========
    ============================== */

    // Card
    Card (
        modifier = modifier
            .width(150.dp)
            .padding(8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = lightBlue
        )
    ) {

        // Container
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            contentAlignment = Alignment.Center
        ) {

            // Layout
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(
                    space = 8.dp,
                    alignment = Alignment.CenterVertically
                ),
                modifier = Modifier
                    .padding(8.dp)
            ) {

                // Profile icon circle
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(
                            color = lightBlue2,
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {

                    // Icon
                    Icon(
                        imageVector = Icons.Rounded.Person,
                        contentDescription = "Profile Icon",
                        tint = Color.DarkGray,
                        modifier = Modifier.size(50.dp)
                    )
                }

                // Name
                Text(
                    text = profile.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.Black,
                    textAlign = TextAlign.Center
                )

                // Age
                Text(
                    text = "${profile.age} years old",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray,
                    textAlign = TextAlign.Center
                )

                // Add Friend Button
                Button (
                    onClick = onAddFriend,
                    enabled = !profile.isFriend,

                    shape = RoundedCornerShape(32.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = lightBlue3,
                        disabledContainerColor = Color.Gray
                    )
                ) {

                    // Add friend text
                    Text(
                        text = if (profile.isFriend) "Friended" else "Add Friend",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White
                    )
                }


            }
        }
    }

}

@Composable
@Preview(showSystemUi = false, showBackground = true)
fun ProfileCardPreview() {
    WorkoutAppTheme {
        ProfileCard(ProfileData.myProfile)
    }
}
