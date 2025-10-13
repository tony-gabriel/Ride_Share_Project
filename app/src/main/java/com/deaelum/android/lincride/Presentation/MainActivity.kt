package com.deaelum.android.lincride.Presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
import androidx.compose.material.icons.filled.AirplaneTicket
import androidx.compose.material.icons.filled.Campaign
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
import com.deaelum.android.lincride.Presentation.components.reuseables.HandleBar
import com.deaelum.android.lincride.Presentation.components.reuseables.TopActionButton
import com.deaelum.android.lincride.R
import com.deaelum.android.lincride.domain.data.RideState
import com.deaelum.android.lincride.ui.theme.LincRideTheme
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LincRideTheme {
                MainScreen()

            }
        }
    }
}


@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var destination by remember { mutableStateOf("") }

    val location = LatLng(6.5244, 3.3792)
    val positionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(location, 16.5f)
    }

    Scaffold(
        bottomBar = {
            BottomNavBar(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {

            GoogleMap(
                modifier = Modifier.fillMaxSize(),
                cameraPositionState = positionState,
                uiSettings = MapUiSettings(
                    zoomControlsEnabled = false,
                    myLocationButtonEnabled = false,
                )
            ){
                // Add markers based on state
                Marker(
                    state = MarkerState(position = location),
                    title = "Current Location"
                )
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
                rideState = RideState.Initial,
                onClick = {}
            )

            BottomSheet(
                destinationText = destination,
                onDestinationChange = { destination = it },
                modifier = Modifier.align(Alignment.BottomCenter)
            )

        }
    }


}

@Composable
fun BottomSheet(
    modifier: Modifier = Modifier,
    destinationText: String,
    onDestinationChange: (String) -> Unit,
    onConfirmDestination: () -> Unit = {}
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
            .clickable { onClick }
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