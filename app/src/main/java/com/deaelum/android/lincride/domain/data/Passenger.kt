package com.deaelum.android.lincride.domain.data

import androidx.compose.ui.graphics.painter.Painter

data class Passenger(
    val name: String,
    val rating: String,
    val pickupPoint: String,
    val isVerified: Boolean = true,
)