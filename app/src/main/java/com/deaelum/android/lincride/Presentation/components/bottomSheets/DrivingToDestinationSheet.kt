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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.deaelum.android.lincride.Presentation.components.reuseables.EmergencyButton
import com.deaelum.android.lincride.Presentation.components.reuseables.HandleBar
import com.deaelum.android.lincride.Presentation.components.reuseables.OutlineButton
import com.deaelum.android.lincride.R
import com.deaelum.android.lincride.domain.data.Passenger

@Composable
fun DrivingToDestinationSheet(
    modifier: Modifier = Modifier,
    progress: Float,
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
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Heading to",
                        style = MaterialTheme.typography.titleMedium,
                    )

                    Column(horizontalAlignment = Alignment.End) {
                        Text("Community Road", style = MaterialTheme.typography.titleSmall)
                        Row {
                            Text(
                                "To drop off",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Light,
                                fontStyle = FontStyle.Italic
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Image(
                                painter = painterResource(id = R.drawable.img_avatar_3),
                                contentDescription = "avatar",
                                modifier = Modifier
                                    .size(14.dp)
                                    .clip(CircleShape)
                                    .border(1.dp, color = Color(0xFFD27B0D), shape = CircleShape)

                            )
                        }
                    }
                }

                Box(modifier = Modifier.fillMaxWidth()) {
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = Color(0xFFF0F0F0),
                        trackColor = Color(0xFF60B527),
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

                Spacer(modifier = Modifier.height(8.dp))

                RoutePoint(
                    icon = R.drawable.ic_route_start,
                    label = "Starting Point",
                    address = "Ladipo Oluwole Street",
                    iconColor = Color(0xFF4A941C),
                    trailColor = Color(0xFF60B527),
                )

                RoutePoint(
                    icon = R.drawable.img_avatar_2,
                    label = "Drop-off 1",
                    address = passengers[0].pickupPoint,
                    iconColor = Color(0xFF60B527),
                    trailColor = Color(0xFFD27B0D),
                    showAvatar = true,
                    isActive = true
                )

                RoutePoint(
                    icon = R.drawable.img_avatar_2,
                    label = "Drop-off 2",
                    address = passengers[1].pickupPoint,
                    iconColor = Color(0xFFD27B0D),
                    trailColor = Color.Gray,
                    showAvatar = true,
                )

                RoutePoint(
                    icon = R.drawable.ic_route_end,
                    label = "Destination",
                    address = "Community Road",
                    iconColor = Color(0xFF4A941C),
                    trailColor = Color(0xFF60B527),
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

                Spacer(modifier = Modifier.height(16.dp))

                OutlineButton(text = "Share Ride Info")

                Spacer(modifier = Modifier.height(8.dp))


            }

        }
    }
}


@Composable
fun RoutePoint(
    icon: Int,
    label: String,
    address: String,
    iconColor: Color,
    trailColor: Color,
    showAvatar: Boolean = false,
    isActive: Boolean = false,
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center) {
            if (showAvatar) {
                Image(
                    painter = painterResource(id = icon),
                    contentDescription = "avatar",
                    modifier =
                        Modifier.size(14.dp)
                            .border(1.dp, color = iconColor, shape = CircleShape)
                            .clip(CircleShape)
                )
            }else{
                androidx.compose.material3.Icon(
                    imageVector = ImageVector.vectorResource(id = R.drawable.ic_route_start),
                    contentDescription = "avatar",
                    modifier = Modifier.size(14.dp)
                )
            }

            if (label != "Destination") {
                androidx.compose.material3.Icon(
                    imageVector = ImageVector.vectorResource(id = R.drawable.ic_route_trail),
                    contentDescription = "avatar",
                    tint = trailColor,
                    modifier = Modifier.size(height = 50.dp, width = 14.dp)
                )
            }
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                label,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Light,
                color = if (showAvatar){
                    iconColor
                }else{
                    Color.Gray
                }
            )
            Text(address, style = MaterialTheme.typography.titleSmall)

            Spacer(modifier = Modifier.height(8.dp))

            if(isActive){
                Box(
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.align(Alignment.CenterEnd)
                            .clip(shape = RoundedCornerShape(5.dp))
                            .background(Color.Gray.copy(alpha = 0.2f)),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Through Aromire Str. - 4 min",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 10.sp,
                            fontStyle = FontStyle.Italic,
                            modifier = Modifier.padding(
                                end = 10.dp,
                                start = 10.dp,
                                top = 5.dp,
                                bottom = 5.dp
                            ),
                        )
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(2.dp))
                            .height(1.dp)
                            .background(Color.LightGray.copy(alpha = 0.5f))

                    )
                }
            }
        }

        if (showAvatar) {
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .size(24.dp)
                    .border(2.dp, color = iconColor, shape = CircleShape)
            ) {
                Image(
                    painter = painterResource(id = icon),
                    contentDescription = "avatar",
                    modifier = Modifier
                        .size(24.dp)
                        .clip(CircleShape)

                )
            }
        }
    }

}


@Preview(showBackground = true)
@Composable
fun VisualScream(modifier: Modifier = Modifier) {
    DrivingToDestinationSheet(
        progress = 0.1f,
        passengers = mutableListOf(
            //add profile image to passenger
            Passenger(
                name = "Tony Gabriel",
                rating = "4.7",
                pickupPoint = "Ladipo Oluwole Street",
                isVerified = true
            ),
            Passenger(
                name = "Tony Gabriel",
                rating = "4.7",
                pickupPoint = "Ladipo Oluwole Street",
                isVerified = true
            ),
        )
    )
}