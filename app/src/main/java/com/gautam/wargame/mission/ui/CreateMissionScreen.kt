package com.gautam.wargame.mission.ui

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.gautam.wargame.mission.data.model.Mission
import com.gautam.wargame.mission.data.model.ResourcesUsed
import com.gautam.wargame.navigation.DASHBOARD_ROUTE

@Composable
fun CreateMissionScreen(navController: NavController,
    missionViewModel: MissionViewModel = hiltViewModel()
){
    var title by remember { mutableStateOf("") }
    var missionType by remember { mutableStateOf("ATTACK") }
    var terrain by remember { mutableStateOf("PLAIN") }
    var troopCount by remember { mutableStateOf("") }
    var enemyStrength by remember { mutableStateOf("") }
    var ammo by remember { mutableStateOf("") }
    var fuel by remember { mutableStateOf("") }
    var food by remember { mutableStateOf("") }

    val isLoading by missionViewModel.isLoading.collectAsState()
    val error by missionViewModel.error.collectAsState()
    val missionSavedSuccessfully by missionViewModel.missionSavedSuccessfully.collectAsState()
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ){

        Text("Create Mission", style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Mission Title") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = missionType,
            onValueChange = { missionType = it },
            label = { Text("Mission Type (ATTACK / DEFEND / SCOUT)") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = terrain,
            onValueChange = { terrain = it },
            label = { Text("Terrain (PLAIN / FOREST / MOUNTAIN)") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = troopCount,
            onValueChange = { troopCount = it },
            label = { Text("Troop Count") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = enemyStrength,
            onValueChange = { enemyStrength = it },
            label = { Text("Enemy Strength") },
            modifier = Modifier.fillMaxWidth()
        )

        Text("Resources Used", style = MaterialTheme.typography.titleMedium)

        OutlinedTextField(
            value = ammo,
            onValueChange = { ammo = it },
            label = { Text("Ammo") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = fuel,
            onValueChange = { fuel = it },
            label = { Text("Fuel") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = food,
            onValueChange = { food = it },
            label = { Text("Food") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                val mission = Mission(
                    title = title.toString(),
                    missionType = missionType,
                    terrain = terrain,
                    troopCount = troopCount.toIntOrNull() ?: 0,
                    enemyStrength = enemyStrength.toIntOrNull() ?: 0,
                    resourcesUsed = ResourcesUsed(
                        ammo = ammo.toIntOrNull() ?: 0,
                        fuel = fuel.toIntOrNull() ?: 0,
                        food = food.toIntOrNull() ?: 0
                    )
                )
                missionViewModel.createMission(mission)
                if (missionSavedSuccessfully){
                    Toast.makeText(context,"Mission saved successfully",
                        Toast.LENGTH_SHORT).show()
                    navController.navigate(DASHBOARD_ROUTE)
                }

            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !isLoading
        ) {
            Text(if (isLoading) "Creating..." else "Create Mission")
        }

        error?.let {
            Text(text = it, color = MaterialTheme.colorScheme.error)
        }
    }
}


