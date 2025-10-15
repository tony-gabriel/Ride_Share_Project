package com.deaelum.android.lincride.Presentation.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraph
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.deaelum.android.lincride.Presentation.ui.MainScreen
import com.deaelum.android.lincride.Presentation.ui.TripEndedScreen
import com.deaelum.android.lincride.Presentation.viewModel.RideViewModel
import com.deaelum.android.lincride.domain.data.TripEarnings
import com.deaelum.android.lincride.domain.model.RideEvent

@Composable
fun NavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    viewModel: RideViewModel = hiltViewModel()
) {

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {

        composable(Screen.Home.route) {
            MainScreen()
        }
        composable(Screen.EndTripScreen.route) {
            TripEndedScreen(
                earnings = TripEarnings(),
                onNewTrip = {
                    viewModel.handleEvent(RideEvent.TripCompleted)
                }
            )
        }

    }

}