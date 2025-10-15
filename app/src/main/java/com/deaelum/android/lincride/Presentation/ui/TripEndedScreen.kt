package com.deaelum.android.lincride.Presentation.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.deaelum.android.lincride.Presentation.components.reuseables.FilledButton
import com.deaelum.android.lincride.Presentation.viewModel.RideViewModel
import com.deaelum.android.lincride.R
import com.deaelum.android.lincride.domain.data.Passenger
import com.deaelum.android.lincride.domain.data.TripEarnings
import com.deaelum.android.lincride.domain.model.RideState


@Composable
fun TripEndedScreen(
    modifier: Modifier = Modifier,
    earnings: TripEarnings,
    onNewTrip: () -> Unit = {},
) {
    val scrollState = rememberScrollState()

 Column(modifier = Modifier
     .fillMaxSize()
     .background(
         brush = Brush.verticalGradient(
             colors = listOf(
                 Color(0xFF064B22),
                 Color(0xFF1AD06A),
                 Color(0xFF0EB451),
             )
         )
     ).verticalScroll(scrollState),
     verticalArrangement = Arrangement.SpaceBetween
 ) {
         Column(modifier = Modifier.fillMaxWidth()) {
                 IconButton(
                     onClick = onNewTrip,
                     modifier = Modifier
                         .padding(16.dp)
                         .size(36.dp),
                     colors = IconButtonDefaults.iconButtonColors(
                         containerColor = Color.White.copy(alpha = 0.7f)
                     ),
                 ) {
                     Icon(
                         imageVector = Icons.Default.Close,
                         contentDescription = "Close",
                         tint = Color.Black
                     )
                 }

                 Column(
                     modifier = Modifier
                         .fillMaxWidth()
                         .padding( horizontal = 20.dp),
                     horizontalAlignment = Alignment.CenterHorizontally,
                     verticalArrangement = Arrangement.Center
                 ) {
                     Box(
                         modifier = Modifier
                             .clip(CircleShape)
                             .background(color = Color(0xFF146032))
                             .size(120.dp)
                             .border(
                                 width = 2.dp,
                                 color = Color.White.copy(alpha = 0.3f),
                                 shape = CircleShape
                             ),
                         contentAlignment = Alignment.Center
                     ) {
                         Column(horizontalAlignment = Alignment.CenterHorizontally) {

                             Text(
                                 "CO₂", color = Color(0xFF2DE1A0),
                                 style = MaterialTheme.typography.bodyMedium
                             )
                             Text(
                                 earnings.co2Saved,
                                 color = Color.White,
                                 style =
                                     MaterialTheme.typography.bodyMedium,
                                 fontWeight = FontWeight.Bold
                             )
                             Text(
                                 "So far this month", color = Color(0xFF2DE1A0),
                                 style = MaterialTheme.typography.bodySmall,
                                 fontSize = 10.sp
                             )
                         }
                     }

                     Spacer(modifier = Modifier.height(15.dp))

                     Text(
                         "Trip Complete! Thank You.",
                         color = Color.White,
                         style = MaterialTheme.typography.titleLarge,
                         fontSize = 20.sp,
                         fontWeight = FontWeight.Bold
                     )

                     Spacer(modifier = Modifier.height(8.dp))

                     Text(
                         "Another successful trip, well done!",
                         color = Color.White.copy(alpha = 0.9f),
                         style = MaterialTheme.typography.bodyMedium,
                     )

                     Spacer(modifier = Modifier.height(30.dp))

                     Text(
                         "☀️Carbon Emission Avoided: ~1.2 km private car equivalent",
                         color = Color.White,
                         style = MaterialTheme.typography.bodySmall
                     )

                 }
             }

             //here
             Spacer(modifier = Modifier.height(30.dp))

             Surface(
                 modifier = Modifier
                     .fillMaxWidth(),
                 shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                 color = Color.White
             ) {

                 Column(
                     modifier = Modifier
                         .fillMaxWidth()
                         .padding(24.dp)
                 ) {
                     Text(
                         "You helped ${earnings.ridersHelped} riders get to their destinations.",
                         style = MaterialTheme.typography.bodyMedium,
                         textAlign = TextAlign.Center,
                         color = Color(0xFF146032),
                         modifier = Modifier.fillMaxWidth()
                     )

                     Spacer(modifier = Modifier.height(20.dp))

                     Text(
                         "Rate your passengers",
                         textAlign = TextAlign.Center,
                         style = MaterialTheme.typography.titleLarge,
                         fontSize = 18.sp,
                         fontWeight = FontWeight.SemiBold,
                         modifier = Modifier.fillMaxWidth()
                     )

                     Spacer(modifier = Modifier.height(16.dp))

                     PassengerRating(passenger)
                     PassengerRating(passenger2)

                     Spacer(modifier = Modifier.height(16.dp))

                     ShowEarnings(earnings = earnings)

                     Spacer(modifier = Modifier.height(16.dp))

                     Row(
                         modifier = Modifier.fillMaxWidth(),
                         horizontalArrangement = Arrangement.spacedBy(12.dp)
                     ) {
                         FilledButton(
                             text = "Earnings History",
                             textColor = Color.Black,
                             backgroundColor = Color.Gray.copy(alpha = 0.2f),
                             modifier = Modifier.weight(1f)

                         )
                         FilledButton(
                             text = "New Trip",
                             modifier = Modifier.weight(1f),
                             onClick = onNewTrip
                         )
                     }
                 }
             }

         }

}


@Composable
fun ShowEarnings(modifier: Modifier = Modifier, earnings: TripEarnings) {

    Column(modifier = Modifier.fillMaxWidth()) {

        Text(
            "Earnings for This Trip",
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleLarge,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        EarningText(label = "Net Earnings", amount = earnings.netEarnings)
        EarningText(label = "Bonus", amount = earnings.bonus)
        EarningText(label = "Commission", amount = earnings.commission)

    }

}


@Composable
fun PassengerRating(passenger: Passenger) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {

        Image(
            painter = painterResource(id = R.drawable.img_avatar),
            contentDescription = "avatar",
            modifier = Modifier
                .size(40.dp)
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
                    imageVector = Icons.Outlined.LocationOn,
                    contentDescription = null,
                    tint = Color.Gray,
                    modifier = Modifier.size(16.dp)
                )

                Spacer(modifier = Modifier.width(4.dp))

                Text(
                    text = "Pick-upPoint: ${passenger.pickupPoint}",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Light
                )
            }
        }

        TextButton(onClick = { }) {
            Text("Rate now", color = Color.Black)
        }
    }
    Spacer(modifier = Modifier.height(16.dp))
}

@Composable
fun EarningText(label: String, amount: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            label,
            style = MaterialTheme.typography.bodyMedium
        )
        Text(
            amount,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}


@Preview(showBackground = true)
@Composable
fun VisualScreed(modifier: Modifier = Modifier) {
    TripEndedScreen(earnings = TripEarnings())
}

val passenger = Passenger(
    name = "Tony Gabriel",
    rating = "4.7",
    pickupPoint = "Ladipo Oluwole Street",
    isVerified = true
)

val passenger2 = Passenger(
    name = "Nneka Chukwu",
    rating = "4.7",
    pickupPoint = "Ladipo Oluwole Street",
    isVerified = true
)