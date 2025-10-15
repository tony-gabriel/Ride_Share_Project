package com.deaelum.android.lincride.domain.model

import com.deaelum.android.lincride.domain.data.TripEarnings
import com.google.android.gms.maps.model.LatLng

sealed class RideState {
    object Initial : RideState()

    object OfferingRide : RideState()

    data class DrivingToPickup(
        val progress: Float = 0f,
        val currentLocation: LatLng,
        val pickupLocation: LatLng,
        val estimatedTime: String = "4 min away"
    ) : RideState()

    object AtPickup : RideState()

    data class DrivingToDestination(
        val progress: Float = 0f,
        val currentLocation: LatLng,
        val destinationLocation: LatLng,
        val estimatedTime: String = "8 min"
    ) : RideState()

    data class TripEnded(val earnings: TripEarnings) : RideState()

    data class Error(val message: String, val type: ErrorType) : RideState()
}

enum class ErrorType {
    NETWORK_ERROR,
    MAP_ERROR,
    LOCATION_ERROR,
    UNKNOWN
}