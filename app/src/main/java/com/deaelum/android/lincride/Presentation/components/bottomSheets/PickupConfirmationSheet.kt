package com.deaelum.android.lincride.Presentation.components.bottomSheets

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.LayoutModifier
import androidx.compose.ui.layout.Measurable
import androidx.compose.ui.layout.MeasureResult
import androidx.compose.ui.layout.MeasureScope
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.dp
import com.deaelum.android.lincride.Presentation.components.reuseables.EmergencyButton
import com.deaelum.android.lincride.Presentation.components.reuseables.HandleBar
import com.deaelum.android.lincride.Presentation.components.reuseables.OutlineButton
import com.deaelum.android.lincride.Presentation.components.reuseables.SwipeActionButton
import com.deaelum.android.lincride.R
import com.deaelum.android.lincride.domain.data.Passenger

@Composable
fun PickUpConfirmationSheet(
    modifier: Modifier = Modifier,
    passenger: Passenger?,
    onPickedUp: () -> Unit = {},
    onDeclined: () -> Unit = {},
    passengers: List<Passenger>
) {

    Column(modifier = modifier) {
        EmergencyButton(modifier = Modifier.padding(16.dp))

        Surface(
            modifier = Modifier
                .fillMaxWidth(),
            color = Color.White,
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
            shadowElevation = 8.dp
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            ) {

                HandleBar(modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Rider is arriving...",
                        style = MaterialTheme.typography.titleMedium,
                    )

                    Column(horizontalAlignment = Alignment.End) {
                        Text("04:45", style = MaterialTheme.typography.titleMedium)
                        Text(
                            "Waiting time",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Light
                        )
                    }
                }

                passenger?.let {
                    PassengerCard2(passenger = it, onPickedUp = onPickedUp, onDeclined = onDeclined, passengers = passengers)
                }

                Spacer(modifier = Modifier.height(16.dp))

                OutlineButton(text = "Share Ride Info")

                Spacer(modifier = Modifier.height(8.dp))


            }

        }


    }

}


@Composable
fun PassengerCard2(
    passenger: Passenger?,
    onPickedUp: () -> Unit = {},
    onDeclined: () -> Unit = {},
    passengers: List<Passenger>
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Column {
            Text(
                text = "To Pick up",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(10.dp)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, bottom = 16.dp, end = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Image(
                    painter = painterResource(id = R.drawable.img_avatar),
                    contentDescription = "avatar",
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        passenger?.name?.let {
                            Text(
                                it,
                                style = MaterialTheme.typography.titleSmall
                            )
                        }

                        if (passenger?.isVerified == true) {
                            Spacer(modifier = Modifier.width(4.dp))
                            Image(
                                painter = painterResource(id = R.drawable.ic_verify),
                                contentDescription = "Verified",
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = Color(0xFFFFA000),
                            modifier = Modifier.size(16.dp)
                        )

                        Spacer(modifier = Modifier.width(4.dp))

                        passenger?.rating?.let {
                            Text(
                                it,
                                style = MaterialTheme.typography.bodySmall,
                                fontStyle = FontStyle.Italic,
                                fontWeight = FontWeight.Light
                            )
                        }
                    }
                }

                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.End
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { }) {
                            Image(
                                painter = painterResource(id = R.drawable.ic_msg),
                                contentDescription = "Message",
                                modifier = Modifier.size(48.dp)
                            )
                        }
                        IconButton(onClick = { }) {
                            Icon(Icons.Default.Phone, contentDescription = "Call")
                        }
                    }
                }
            }

        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(2.dp))
                .height(1.dp)
                .background(Color.LightGray.copy(alpha = 0.5f))

        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(R.drawable.ic_range_1),
                contentDescription = "Range",
                modifier = Modifier.padding(start = 20.dp, end = 20.dp)
            )

            Column {
                Text(
                    text = "Pick-up point",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Light
                )

                passenger?.pickupPoint?.let {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        SwipeActionButton(
            modifier = Modifier.fillMaxWidth(),
            onAccept = onPickedUp,
            onDecline = onDeclined,
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Available \nseats", style = MaterialTheme.typography.bodySmall)
            Text(
                "${passengers.size}",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold
            )

            Text("Passengers \naccepted", style = MaterialTheme.typography.bodySmall)

            Row {
                Image(
                    painter = painterResource(id = R.drawable.img_avatar_2),
                    contentDescription = "avatar",
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                )
                Image(
                    painter = painterResource(id = R.drawable.img_avatar_3),
                    contentDescription = "avatar",
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                )
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(Color.Gray.copy(alpha = 0.1f))
                )
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun VisualScreen(modifier: Modifier = Modifier) {
    PickUpConfirmationSheet(
        passenger = Passenger(
            name = "Nneka Chukwu",
            rating = "4.7",
            pickupPoint = "Ladipo Oluwole Street",
            isVerified = true
        ),
        passengers = listOf(
            Passenger(
                name = "Nneka Chukwu",
                rating = "4.7",
                pickupPoint = "Ladipo Oluwole Street",
                isVerified = true
            )
        )
    )

}