package com.deaelum.android.lincride.domain.data

sealed class RideState {
    object Initial : RideState()
    object OfferingRide : RideState()
    data class DrivingToPickup(val progress: Float = 0f) : RideState()
    object AtPickup : RideState()
    data class DrivingToDestination(val progress: Float = 0f) : RideState()
    data class TripEnded(val earnings: TripEarnings) : RideState()
}