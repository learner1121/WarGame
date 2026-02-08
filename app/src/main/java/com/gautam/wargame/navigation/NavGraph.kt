package com.gautam.wargame.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.gautam.wargame.mission.ui.CreateMissionScreen
import com.gautam.wargame.mission.ui.DashboardScreen
import com.gautam.wargame.mission.ui.MissionListScreen
import com.gautam.wargame.userInterface.AuthScreen

@Composable
fun NavGraph(){
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = AUTH_ROUTE
    ){
        composable(AUTH_ROUTE) {
            AuthScreen(
                onAuthSuccess = {
                    navController.navigate(DASHBOARD_ROUTE) {
                        popUpTo(AUTH_ROUTE) { inclusive = true }
                    }
                }
            )
        }

        composable(DASHBOARD_ROUTE) {
            DashboardScreen(
                onCreateMission = {
                    navController.navigate(CREATE_MISSION_ROUTE)
                },
                onViewMissions = {
                    navController.navigate(MISSION_LIST_ROUTE)
                }
            )
        }

        composable(CREATE_MISSION_ROUTE) {
            CreateMissionScreen(navController)
        }

        composable(MISSION_LIST_ROUTE) {
            MissionListScreen()
        }
    }
}