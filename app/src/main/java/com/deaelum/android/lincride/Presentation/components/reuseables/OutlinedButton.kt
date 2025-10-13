package com.deaelum.android.lincride.Presentation.components.reuseables

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.tv.material3.OutlinedButtonDefaults

@Preview(showBackground = true)
@Composable
fun OutlineButton(
    modifier: Modifier = Modifier,
    backgroundColor: Color = Color.Black,
    textColor: Color = Color.Black,
    text: String = "",
    enabled: Boolean = false,
    onClick: () -> Unit = {},
) {

    OutlinedButton(
        onClick = onClick,
        border = ButtonDefaults.outlinedButtonBorder.copy(width = 1.dp),
        colors = ButtonDefaults.outlinedButtonColors(
            contentColor = textColor
        ),
        enabled = enabled,
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp),
    ) {
        Text(text)
    }
}