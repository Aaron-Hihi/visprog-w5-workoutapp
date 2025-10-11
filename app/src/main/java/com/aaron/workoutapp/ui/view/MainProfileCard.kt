package com.aaron.workoutapp.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Fireplace
import androidx.compose.material.icons.rounded.Group
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aaron.workoutapp.ui.data.ProfileData
import com.aaron.workoutapp.ui.model.Profile
import com.aaron.workoutapp.ui.theme.WorkoutAppTheme
import com.aaron.workoutapp.ui.theme.blue
import com.aaron.workoutapp.ui.theme.blue2
import com.aaron.workoutapp.ui.theme.blue3
import com.aaron.workoutapp.ui.theme.lightBlue
import com.aaron.workoutapp.ui.theme.lightBlue2
import com.aaron.workoutapp.ui.theme.lightBlue3
import com.aaron.workoutapp.ui.theme.orange

@Composable
fun MainProfileCard(profile: Profile,
                    modifier: Modifier = Modifier)
{

    /* ==============================
    ========== VARIABLES ==========
    ============================== */

    /* ==============================
    ========== UI LAYOUT ==========
    ============================== */

    Card(
        modifier = modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = blue
        )
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            // Profile circle icon
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(color = blue2, shape = CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.Person,
                    contentDescription = "Profile Icon",
                    tint = Color.DarkGray,
                    modifier = Modifier.size(50.dp)
                )
            }

            // Profile info section
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.weight(1f)
            ) {

                // Name & Age
                Text(
                    text = "${profile.name}, ${profile.age}",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.Black
                )

                // Height & Weight
                Text(
                    text = "${profile.height.toInt()} cm / ${profile.weight.toInt()} kg",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )

                // Stats row
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.LocalFireDepartment,
                            contentDescription = "Streak Icon",
                            tint = orange,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = profile.streakAmount.toString(),
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Gray
                        )
                    }

                    Row (
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Group,
                            contentDescription = "Friends Icon",
                            tint = blue3,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = profile.friendAmount().toString(),
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Gray
                        )
                    }
                }
            }
        }
    }
}


@Composable
@Preview(showSystemUi = false, showBackground = true)
fun MainProfileCardPreview() {
    WorkoutAppTheme {
        MainProfileCard(ProfileData.myProfile)
    }
}
