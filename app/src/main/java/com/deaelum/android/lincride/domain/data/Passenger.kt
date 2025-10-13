package com.deaelum.android.lincride.domain.data

data class Passenger(
    val name: String,
    val rating: String,
    val pickupPoint: String,
    val isVerified: Boolean = true
)