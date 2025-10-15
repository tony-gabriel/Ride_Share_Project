package com.deaelum.android.lincride.domain.model

sealed class RideEvent {
    object AppLoad : RideEvent()
    object OfferRideClicked : RideEvent()
    object StartDrivingToPickup : RideEvent()
    object ArrivedAtPickup : RideEvent()
    object PickupConfirmed : RideEvent()
    object StartDrivingToDestination : RideEvent()
    object ArrivedAtDestination : RideEvent()
    object TripCompleted : RideEvent()
}