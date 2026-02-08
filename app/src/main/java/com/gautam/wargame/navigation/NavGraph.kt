package com.gautam.wargame.navigation

import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.gautam.wargame.mission.ui.AuthScreen
import com.gautam.wargame.mission.ui.DashboardScreen
import com.gautam.wargame.mission.ui.CreateMissionScreen
import com.gautam.wargame.mission.ui.MissionListScreen
import com.google.firebase.auth.FirebaseAuth

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    var isLoggedIn by remember {
        mutableStateOf(FirebaseAuth.getInstance().currentUser != null)
    }

    // 🔑 Listen to Firebase auth state
    DisposableEffect(Unit) {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            isLoggedIn = auth.currentUser != null
        }
        FirebaseAuth.getInstance().addAuthStateListener(listener)
        onDispose { FirebaseAuth.getInstance().removeAuthStateListener(listener) }
    }

    // 🔁 React to auth changes
    LaunchedEffect(isLoggedIn) {
        navController.navigate(
            if (isLoggedIn) DASHBOARD_ROUTE else AUTH_ROUTE
        ) {
            popUpTo(0) { inclusive = true }
        }
    }

    NavHost(
        navController = navController,
        startDestination = if (isLoggedIn) DASHBOARD_ROUTE else AUTH_ROUTE
    ) {

        composable(AUTH_ROUTE) {
            AuthScreen(
                onAuthSuccess = {
                    // no manual navigation needed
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
