package com.aaron.workoutapp.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.RemoveCircle
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aaron.workoutapp.ui.data.WorkoutData
import com.aaron.workoutapp.ui.model.Workout
import com.aaron.workoutapp.ui.model.iconRes
import com.aaron.workoutapp.ui.theme.WorkoutAppTheme
import com.aaron.workoutapp.ui.theme.blue
import com.aaron.workoutapp.ui.theme.blue2
import com.aaron.workoutapp.ui.theme.blue3
import com.aaron.workoutapp.ui.theme.green
import com.aaron.workoutapp.ui.theme.green2

@Composable
fun WorkoutCard(workout: Workout,
                onAddWorkout: () -> Unit = {},
                modifier: Modifier = Modifier)
{
    /* ==============================
    ========== VARIABLES ==========
    ============================== */

    /* ==============================
    ========== UI LAYOUT ==========
    ============================== */

    // Card
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = green
        )
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(
                space = 12.dp)
        ) {

            // Profile circle icon
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(color = green2, shape = CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Image (
                    painter = painterResource(workout.iconRes),
                    contentDescription = "Icon",
                    modifier = Modifier
                        .fillMaxSize(0.75f)
                )
            }

            // Workout info section
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.weight(1f)
            ) {

                // Name & Age
                Text(
                    text = workout.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.Black
                )

                // Height & Weight
                Text(
                    text = workout.category,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }

            // Add button
            IconButton(
                onClick = onAddWorkout,
                modifier = Modifier
                    .size(40.dp)
            ) {
                Icon(
                    imageVector = if (workout.isSelected) Icons.Default.RemoveCircle
                                else Icons.Default.AddCircle,
                    contentDescription = if (workout.isSelected) "Selected"
                                else "Not Selected",
                    tint = if (workout.isSelected) Color.Red
                                else blue3,
                    modifier = Modifier
                        .fillMaxSize()
                )
            }
        }
    }
}


@Composable
@Preview(showSystemUi = false, showBackground = true)
fun WorkoutCardPreview() {
    WorkoutAppTheme {
        WorkoutCard(WorkoutData.workouts[0])
    }
}
