package com.deaelum.android.lincride.Presentation.ui

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.deaelum.android.lincride.Presentation.components.bottomSheets.DrivingToDestinationSheet
import com.deaelum.android.lincride.Presentation.components.bottomSheets.DrivingToPickUpSheet
import com.deaelum.android.lincride.Presentation.components.bottomSheets.PickUpConfirmationSheet
import com.deaelum.android.lincride.Presentation.components.reuseables.HandleBar
import com.deaelum.android.lincride.Presentation.components.reuseables.LoadingDialog
import com.deaelum.android.lincride.Presentation.components.reuseables.TopActionButton
import com.deaelum.android.lincride.Presentation.viewModel.RideViewModel
import com.deaelum.android.lincride.R
import com.deaelum.android.lincride.domain.model.RideEvent
import com.deaelum.android.lincride.domain.model.RideState
import com.deaelum.android.lincride.domain.model.RouteCoordinates
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.CameraPositionState
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState

@Composable
fun MainScreen(viewModel: RideViewModel = hiltViewModel()) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var destination by remember { mutableStateOf("") }

    val rideState by viewModel.rideState.collectAsState()
    val passengers by viewModel.passengers.collectAsStateWithLifecycle()
    val isMapLoaded by viewModel.isMapLoaded.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.handleEvent(RideEvent.AppLoad)
    }



    Scaffold(
        bottomBar = {
            if (rideState is RideState.Initial) {
                BottomNavBar(
                    selectedTab = selectedTab,
                    onTabSelected = { selectedTab = it }
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {

            MapViewLayout(
                rideState = rideState,
                onMapLoaded = { viewModel.onMapLoaded() },
                onMapError = { viewModel.onMapError(it) }
            )

            if (!isMapLoaded) {
                LoadingDialog()
            }

            FloatingActionButton(
                onClick = {},
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(16.dp)
                    .clip(shape = CircleShape),
                containerColor = Color.White
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_location),
                    contentDescription = "My Location"
                )
            }

            TopActionButton(
                modifier = Modifier.align(Alignment.TopCenter),
                rideState = rideState,
                onClick = {}
            )

            // Bottom Sheets based on state
            when (val state = rideState) {
                is RideState.Initial -> {
                    BottomSheet(
                        destinationText = destination,
                        onDestinationChange = { destination = it },
                        modifier = Modifier.align(Alignment.BottomCenter),
                        onOfferRideClicked = { viewModel.handleEvent(RideEvent.OfferRideClicked) }
                    )
                }

                is RideState.OfferingRide -> {
                    viewModel.handleEvent(RideEvent.OfferRideClicked)
                }

                is RideState.DrivingToPickup -> {
                    DrivingToPickUpSheet(
                        modifier = Modifier.align(Alignment.BottomCenter),
                        progress = state.progress,
                        passengers = passengers,
                        estimatedTime = state.estimatedTime
                    )
                }

                is RideState.AtPickup -> {
                    PickUpConfirmationSheet(
                        modifier = Modifier.align(Alignment.BottomCenter),
                        passenger = passengers.firstOrNull(),
                        onPickedUp = {
                            viewModel.handleEvent(RideEvent.PickupConfirmed)
                        },
                        onDeclined = { viewModel.handleEvent(RideEvent.AppLoad) },
                        passengers = passengers
                    )
                }

                is RideState.DrivingToDestination -> {
                    DrivingToDestinationSheet(
                        modifier = Modifier.align(Alignment.BottomCenter),
                        progress = state.progress,
                        passengers = passengers,
                        //estimatedTime = state.estimatedTime
                    )
                }

                is RideState.TripEnded -> {
                    TripEndedScreen(
                        earnings = state.earnings,
                        onNewTrip = {
                            viewModel.handleEvent(RideEvent.TripCompleted)
                        }
                    )
                }

                is RideState.Error -> {}
            }

        }
    }


}


@Composable
fun MapViewLayout(
    modifier: Modifier = Modifier,
    rideState: RideState,
    onMapLoaded: () -> Unit,
    onMapError: (String) -> Unit
) {

    var location = RouteCoordinates.startLocation
    val positionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(location, 16f)
    }

    LaunchedEffect(rideState) {
        when (rideState) {
            is RideState.DrivingToPickup -> {
                location = rideState.currentLocation
                positionState.animate(
                    CameraUpdateFactory.newLatLng(location)
                )
            }

            is RideState.DrivingToDestination -> {
                location = rideState.currentLocation
                positionState.animate(
                    CameraUpdateFactory.newLatLng(location)
                )
            }

            else -> {
                if (rideState is RideState.Initial) {
                    location = RouteCoordinates.startLocation
                    positionState.animate(
                        CameraUpdateFactory.newLatLng(location)
                    )
                }
            }
        }

    }


    GoogleMap(
        modifier = Modifier.fillMaxSize(),
        cameraPositionState = positionState,
        uiSettings = MapUiSettings(
            zoomControlsEnabled = false,
            myLocationButtonEnabled = false,
        ),
        onMapLoaded = onMapLoaded
    ) {
        when (rideState) {
            is RideState.DrivingToPickup -> {
                Marker(
                    state = MarkerState(position = rideState.currentLocation),
                    title = "Current Location",
                )
                Marker(
                    state = MarkerState(position = rideState.pickupLocation),
                    title = "Pickup Location"
                )
            }

            is RideState.DrivingToDestination -> {
                Marker(
                    state = MarkerState(position = rideState.currentLocation),
                    title = "Current Location"
                )
                Marker(
                    state = MarkerState(position = rideState.destinationLocation),
                    title = "Destination"
                )
            }

            else -> {
                var title = "Current Location"
                if (rideState is RideState.AtPickup) {
                    location = RouteCoordinates.pickupLocation
                    title = "Pickup Location"
                } else {
                    location = RouteCoordinates.startLocation
                }
                Marker(
                    state = MarkerState(position = location),
                    title = title
                )
            }
        }
    }
}


@Composable
fun BottomSheet(
    modifier: Modifier = Modifier,
    destinationText: String,
    onDestinationChange: (String) -> Unit,
    onOfferRideClicked: () -> Unit = {}
) {
    Column(modifier = modifier) {
        Surface(
            color = Color(0xFF29E892),
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
            modifier = Modifier
                .fillMaxWidth()
                .offset(y = (14).dp)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_ticket),
                    contentDescription = null,
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    "1 Active campaign",
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Surface(
            modifier = modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)),
            shadowElevation = 16.dp,
            color = Color.White
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                HandleBar(modifier = modifier.align(Alignment.CenterHorizontally))

                Text(
                    text = "Choose your ride mode",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Spacer(Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    QuickActionButton(
                        modifier = Modifier.weight(1f),
                        tColor = Color.Black,
                        color = Color.White,
                        icon = R.drawable.img_1,
                        text = "Join a Ride",
                        subText = "Book your seat",
                    )

                    QuickActionButton(
                        modifier = Modifier.weight(1f),
                        tColor = Color.White,
                        color = Color(0xFF2C75E1),
                        icon = R.drawable.img_2,
                        text = "Offer Ride",
                        subText = "Share your seat",
                        onClick = onOfferRideClicked
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = destinationText,
                    onValueChange = onDestinationChange,
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Where to?") },
                    leadingIcon = {
                        Image(
                            imageVector = ImageVector.vectorResource(id = R.drawable.ic_search),
                            contentDescription = "Search",
                        )
                    },
                    shape = RoundedCornerShape(24.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF2C75E1),
                        unfocusedBorderColor = Color.White,
                        focusedContainerColor = Color(0xFFF5F5F5),
                        unfocusedContainerColor = Color(0xFFF8F8F8)
                    ),
                    singleLine = true
                )

            }
        }
    }

}

@Composable
fun QuickActionButton(
    modifier: Modifier = Modifier,
    tColor: Color,
    color: Color,
    icon: Int,
    text: String,
    subText: String,
    onClick: () -> Unit = {}
) {

    Row(
        modifier = modifier
            .height(60.dp)
            .clip(shape = RoundedCornerShape(16.dp))
            .clickable { onClick() }
            .background(color = color)
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = icon),
            contentDescription = text,
            modifier = Modifier
                .size(35.dp)
                .clip(shape = RoundedCornerShape(4.dp))
        )
        Spacer(modifier = Modifier.width(12.dp))

        Column {
            Text(
                text = text,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = tColor
            )
            Text(
                text = subText,
                style = MaterialTheme.typography.bodyMedium,
                color = tColor.copy(alpha = 0.8f)
            )
        }
    }

}

@Composable
fun BottomNavBar(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit
) {
    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 8.dp
    ) {
        NavigationBarItem(
            icon = {
                Image(
                    painter = painterResource(id = R.drawable.ic_home),
                    contentDescription = "Home"
                )
            },
            label = { Text("Home") },
            selected = selectedTab == 0,
            onClick = { onTabSelected(0) }

        )

        NavigationBarItem(
            icon = {
                Image(
                    painter = painterResource(id = R.drawable.ic_calendar),
                    contentDescription = "History"
                )
            },
            label = { Text("History") },
            selected = selectedTab == 1,
            onClick = { onTabSelected(1) }

        )

        NavigationBarItem(
            icon = {
                Image(
                    painter = painterResource(id = R.drawable.user_avatar),
                    contentDescription = "Profile",
                    modifier = Modifier
                        .size(24.dp)
                        .clip(shape = CircleShape)
                )
            },
            label = { Text("Profile") },
            selected = selectedTab == 2,
            onClick = { onTabSelected(2) }

        )
    }
}