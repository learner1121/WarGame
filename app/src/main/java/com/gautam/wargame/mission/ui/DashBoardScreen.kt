package com.gautam.wargame.mission.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.gautam.wargame.userInterface.LoginViewModel

@Composable
fun DashboardScreen(
    onCreateMission: () -> Unit = {},
    onViewMissions: () -> Unit = {},
    loginViewModel: LoginViewModel = hiltViewModel()
){

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {

        Text(
            text = "WarBoard Dashboard",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = onCreateMission,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Create Mission")
        }

        Button(
            onClick = onViewMissions,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("View Missions")
        }

        Spacer(Modifier.weight(1f))

        OutlinedButton(
            onClick = { loginViewModel.logout() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Logout")
        }
    }
}