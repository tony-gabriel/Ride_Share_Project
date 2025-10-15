package com.deaelum.android.lincride.domain.model

import com.google.android.gms.maps.model.LatLng

object RouteCoordinates {
    val startLocation = LatLng(6.4281, 3.4219)
    val pickupLocation = LatLng(6.4365, 3.4289)
    val destinationLocation = LatLng(6.4433, 3.4359)

    fun interpolatePoints(start: LatLng, end: LatLng, steps: Int): List<LatLng> {
        val points = mutableListOf<LatLng>()

        // Generate interpolated points for smooth animation
        for (i in 0..steps) {
            val fraction = i.toFloat() / steps
            val lat = start.latitude + (end.latitude - start.latitude) * fraction
            val lng = start.longitude + (end.longitude - start.longitude) * fraction
            points.add(LatLng(lat, lng))
        }

        return points
    }

    fun getRouteToPickup(): List<LatLng> = interpolatePoints(startLocation, pickupLocation, 50)
    fun getRouteToDestination(): List<LatLng> = interpolatePoints(pickupLocation, destinationLocation, 50)
}