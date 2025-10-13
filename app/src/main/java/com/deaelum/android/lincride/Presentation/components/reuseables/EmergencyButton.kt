package com.deaelum.android.lincride.Presentation.components.reuseables

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.deaelum.android.lincride.R

@Preview(showBackground = true)
@Composable
fun EmergencyButton(modifier: Modifier = Modifier) {
    Button(
        onClick = { },
        modifier = modifier,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF2196F3)
        ),
        shape = RoundedCornerShape(24.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_emergency),
            contentDescription = "Emergency",
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text("Emergency",
            style = MaterialTheme.typography.bodySmall,
            color = Color.White
        )
    }
}