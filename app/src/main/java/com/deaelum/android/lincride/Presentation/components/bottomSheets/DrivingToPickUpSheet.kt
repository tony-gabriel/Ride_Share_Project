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
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.deaelum.android.lincride.Presentation.components.reuseables.EmergencyButton
import com.deaelum.android.lincride.Presentation.components.reuseables.FilledButton
import com.deaelum.android.lincride.Presentation.components.reuseables.HandleBar
import com.deaelum.android.lincride.R
import com.deaelum.android.lincride.domain.data.Passenger

@Composable
fun DrivingToPickUpSheet(
    modifier: Modifier = Modifier,
    progress: Float,
    passengers: List<Passenger>,
    estimatedTime: String
) {
    Column(modifier = modifier) {
        EmergencyButton(modifier = Modifier.padding(16.dp))

        Surface(
            modifier = modifier
                .fillMaxWidth()
                ,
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
                        text = "Get to pickup...",
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Row(
                        modifier = Modifier
                            .clip(shape = RoundedCornerShape(20.dp))
                            .background(Color(0xFF2196F3).copy(alpha = 0.2f)),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_clock),
                            contentDescription = "Clock",
                            modifier = Modifier.padding(start = 10.dp)
                        )
                        Text(
                            text = estimatedTime,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(
                                end = 10.dp,
                                start = 5.dp,
                                top = 5.dp,
                                bottom = 5.dp
                            ),
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Box(modifier = Modifier.fillMaxWidth()) {
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = Color(0xFFF0F0F0),
                        trackColor = Color(0xFF2196F3),
                        strokeCap = ProgressIndicatorDefaults.LinearStrokeCap,
                    )
                    Image(
                        painter = painterResource(id = R.drawable.ic_car_h),
                        contentDescription = null,
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .offset(x = (progress * 300).dp)
                            .size(50.dp)
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                passengers.firstOrNull()?.let { passenger ->
                    PassengerCard(passenger = passenger)
                }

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
                                .background(Color.Gray.copy(alpha = 0.3f))
                        )
                    }
                }

                FilledButton(
                    text = "Share Ride Info",
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .padding(top = 20.dp, start = 20.dp, end = 20.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

            }
        }

    }
}


@Composable
fun PassengerCard(passenger: Passenger) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .border(5.dp, Color(0xFF2196F3).copy(alpha = 0.4f))
    ) {
        Surface(
            shape = RoundedCornerShape(topStart = 14.dp, topEnd = 14.dp),
            color = Color(0xFFF5F5F5).copy(alpha = 0.5f)
        ) {
            Column {
                Text(
                    text = "To Pick",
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
                            Text(passenger.name, style = MaterialTheme.typography.titleSmall)

                            if (passenger.isVerified) {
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

                            Text(
                                passenger.rating,
                                style = MaterialTheme.typography.bodySmall,
                                fontStyle = FontStyle.Italic,
                                fontWeight = FontWeight.Light
                            )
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
        }

        Surface(
            shape = RoundedCornerShape(bottomStart = 14.dp, bottomEnd = 14.dp),
            color = Color(0xFF29E892).copy(alpha = 0.1f)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(
                    modifier = Modifier.weight(1f),
                ) {
                    Row(
                        modifier = Modifier.padding(bottom = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(R.drawable.ic_range),
                            contentDescription = "Range",
                            modifier = Modifier.padding(start = 20.dp, end = 20.dp)
                        )

                        Column {
                            Text(
                                text = "Pick-up point",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Light
                            )

                            Text(
                                text = passenger.pickupPoint,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 15.dp),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier
                            .clip(shape = RoundedCornerShape(5.dp))
                            .background(Color(0xFF29E892).copy(alpha = 0.2f)),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "ETA - 4 min",
                            style = MaterialTheme.typography.bodySmall,
                            fontStyle = FontStyle.Italic,
                            modifier = Modifier.padding(
                                end = 10.dp,
                                start = 10.dp,
                                top = 5.dp,
                                bottom = 5.dp
                            ),
                        )
                    }

                }
            }

        }
    }


}

@Preview(showBackground = true)
@Composable
fun VisualScreen() {

    DrivingToPickUpSheet(
        progress = 0.3f,
        passengers = listOf(
            Passenger(
                name = "Tony Gabriel",
                rating = "4.7",
                pickupPoint = "Ladipo Oluwole Street",
                isVerified = true
            )
        ),
        estimatedTime = "4 mins away"
    )

}