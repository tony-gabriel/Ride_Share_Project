package com.deaelum.android.lincride.Presentation.components.reuseables

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PaintingStyle.Companion.Stroke
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun CustomCircularProgress(
    modifier: Modifier = Modifier,
    progress: Float,
    trackColor: Color = Color.LightGray,
    progressColor: Color = MaterialTheme.colorScheme.primary,
    strokeWidth: Dp = 4.dp
) {

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Canvas(
            modifier = Modifier.fillMaxSize()
        ) {

            drawCircle(
                color = trackColor,
                radius = size.minDimension / 2 - strokeWidth.toPx() / 2,
                style = Stroke(width = strokeWidth.toPx())
            )

            drawArc(
                color = progressColor,
                startAngle = -90f,
                sweepAngle = progress * 360f,
                useCenter = false,
                style = Stroke(
                    width = strokeWidth.toPx(),
                    cap = StrokeCap.Round
                ),
                size = Size(
                    size.minDimension - strokeWidth.toPx(),
                    size.minDimension - strokeWidth.toPx()
                )
            )
        }
    }

}

@Preview(showBackground = true)
@Composable
fun ScreenVisual(modifier: Modifier = Modifier) {
    CustomCircularProgress(
        progress = 0.3f,
        modifier = Modifier.size(48.dp),
        trackColor = Color.LightGray,
        progressColor = MaterialTheme.colorScheme.primary,
        strokeWidth = 4.dp
    )
}