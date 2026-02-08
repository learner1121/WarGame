package com.gautam.wargame.mission.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.gautam.wargame.mission.data.model.Mission

@Composable
fun MissionListScreen(
    missionViewModel: MissionViewModel = hiltViewModel()
){
    val missions by missionViewModel.missions.collectAsState()
    val isLoading by missionViewModel.isLoading.collectAsState()
    val error by missionViewModel.error.collectAsState()

    LaunchedEffect(Unit) {
        missionViewModel.loadMissions()
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ){
        Text(
            text = "Missions",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(Modifier.height(12.dp))

        when{
            isLoading -> {
                CircularProgressIndicator()
            }
            error != null -> {   Text(
                text = error ?: "",
                color = MaterialTheme.colorScheme.error
            )}
            missions.isEmpty() -> {Text("No mission found")}
            else->{
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(missions) { mission ->
                        MissionItem(mission)
                    }
                }
            }
        }
    }
}
@Composable
private fun MissionItem(mission: Mission){
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ){
        Column(modifier = Modifier.padding(12.dp)) {

            Text(
                text = mission.title,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(Modifier.height(4.dp))

            Text("Type: ${mission.missionType}")
            Text("Terrain: ${mission.terrain}")
            Text("Troops: ${mission.troopCount}")
            Text("Enemy: ${mission.enemyStrength}")

            Spacer(Modifier.height(4.dp))

            Text(
                text = "Status: ${mission.outcome ?: "PENDING"}",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}