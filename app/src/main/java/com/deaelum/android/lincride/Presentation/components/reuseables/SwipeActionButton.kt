package com.deaelum.android.lincride.Presentation.components.reuseables

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardDoubleArrowLeft
import androidx.compose.material.icons.filled.KeyboardDoubleArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.absoluteValue
import kotlin.math.roundToInt

@Preview(showBackground = true)
@Composable
fun SwipeActionButton(
    modifier: Modifier = Modifier,
    onDecline: () -> Unit = {},
    onAccept: () -> Unit = {},
) {

    var offsetX by remember { mutableFloatStateOf(0f) }
    var isCompleted by remember { mutableStateOf(false) }

    val density = LocalDensity.current
    val maxWidth = with(density) { 350.dp.toPx() }
    val threshold = maxWidth * 0.4f // 40% threshold to trigger action

    // Flashing animation for text
    val infiniteTransition = rememberInfiniteTransition(label = "flash")
    val textAlpha by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 0.3f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "textFlash"
    )

    // Spring animation for snap back
    val animatedOffsetX by animateFloatAsState(
        targetValue = if (isCompleted) 0f else offsetX,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "offsetAnimation"
    )

    val draggableState = rememberDraggableState { delta ->
        if (!isCompleted) {
            val newOffset = offsetX + delta
            // Constrain the offset within bounds
            offsetX = newOffset.coerceIn(-maxWidth / 2, maxWidth / 2)
        }
    }

    LaunchedEffect(isCompleted) {
        if (isCompleted) {
            kotlinx.coroutines.delay(300)
            offsetX = 0f
            isCompleted = false
        }
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
    ) {
        // Background gradient
        Box(
            modifier = Modifier
                .height(56.dp)
                .fillMaxWidth()
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFFE53935), // Red
                            Color(0xFFFF5252),
                            Color(0xFF66BB6A),
                            Color(0xFF43A047)  // Green
                        )
                    )
                )
        )

        Row(
            modifier = Modifier
                .height(56.dp)
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Left side text (Didn't show)

            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Default.KeyboardDoubleArrowLeft,
                    contentDescription = null,
                    tint = Color.White.copy(alpha = textAlpha),
                    modifier = Modifier.size(40.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "Didn't show",
                    color = Color.White.copy(textAlpha),
                    style = MaterialTheme.typography.bodyLarge
                )

            }

            // Right side text (Picked up)
            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Picked up",
                    color = Color.White.copy(alpha = textAlpha),
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.Default.KeyboardDoubleArrowRight,
                    contentDescription = null,
                    tint = Color.White.copy(alpha = textAlpha),
                    modifier = Modifier.size(40.dp)
                )
            }


        }


        // Draggable center handle
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .offset { IntOffset(animatedOffsetX.roundToInt(), 0) }
                .draggable(
                    state = draggableState,
                    orientation = Orientation.Horizontal,
                    onDragStopped = { velocity ->
                        when {
                            offsetX < -threshold -> {
                                // Swiped left - Decline
                                isCompleted = true
                                onDecline()
                            }

                            offsetX > threshold -> {
                                // Swiped right - Accept
                                isCompleted = true
                                onAccept()
                            }

                            else -> {
                                // Snap back to center
                                offsetX = 0f
                            }
                        }
                    }
                ),
            contentAlignment = Alignment.Center
        ) {
            // Center indicator (draggable area)
            Box(
                modifier = Modifier
                    .width(80.dp)
                    .height(48.dp),
            )
        }

        // Visual feedback overlay based on swipe direction
        if (offsetX.absoluteValue > threshold * 0.5f) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        when {
                            offsetX < 0 -> Color(0xFFE53935).copy(alpha = 0.3f)
                            else -> Color(0xFF43A047).copy(alpha = 0.3f)
                        }
                    )
            )
        }

    }

}