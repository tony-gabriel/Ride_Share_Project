package com.deaelum.android.lincride.Presentation.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.deaelum.android.lincride.domain.data.Passenger
import com.deaelum.android.lincride.domain.model.RideEvent
import com.deaelum.android.lincride.domain.model.RideState
import com.deaelum.android.lincride.domain.data.TripEarnings
import com.deaelum.android.lincride.domain.model.ErrorType
import com.deaelum.android.lincride.domain.model.RouteCoordinates
import com.deaelum.android.lincride.domain.repository.Repository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RideViewModel @Inject constructor(private val repository: Repository) : ViewModel() {

    private val _rideState = MutableStateFlow<RideState>(RideState.Initial)
    val rideState: StateFlow<RideState> = _rideState.asStateFlow()

    private val _passengers = MutableStateFlow<List<Passenger>>(emptyList())
    val passengers: StateFlow<List<Passenger>> = _passengers.asStateFlow()

    private val _isMapLoaded = MutableStateFlow(false)
    val isMapLoaded: StateFlow<Boolean> = _isMapLoaded.asStateFlow()


    fun handleEvent(event: RideEvent) {

        viewModelScope.launch {
            try {

                when (event) {
                    is RideEvent.AppLoad -> {
                        _rideState.value = RideState.Initial
                    }

                    is RideEvent.OfferRideClicked -> {
                        _rideState.value = RideState.OfferingRide

                        handleEvent(RideEvent.StartDrivingToPickup)
                    }

                    is RideEvent.StartDrivingToPickup -> {
                        loadPassengers()
                        simulateDrivingToPickup()
                    }

                    is RideEvent.ArrivedAtPickup -> {
                        _rideState.value = RideState.AtPickup
                    }

                    is RideEvent.PickupConfirmed -> {
                        viewModelScope.launch {
                            delay(500)
                            handleEvent(RideEvent.StartDrivingToDestination)
                        }
                    }

                    is RideEvent.StartDrivingToDestination -> {
                        simulateDrivingToDestination()
                    }

                    is RideEvent.ArrivedAtDestination -> {
                        _rideState.value = RideState.TripEnded(TripEarnings())
                    }

                    is RideEvent.TripCompleted -> {
                        _rideState.value = RideState.Initial
                    }

                }

            } catch (e: Exception) {
                handleError(e)
            }
        }
    }

    private suspend fun loadPassengers() {
        repository.getPassengers().onSuccess {
            _passengers.value = it
        }
            .onFailure {
                _rideState.value = RideState.Error(
                    "Failed to load Passengers: ${it.message}",
                    type = ErrorType.NETWORK_ERROR
                )
            }
    }

    private fun simulateDrivingToPickup() {
        viewModelScope.launch {
            try {
                val route = RouteCoordinates.getRouteToPickup()

                route.forEachIndexed { index, latLng ->
                    val progress = index.toFloat() / route.size
                    _rideState.value = RideState.DrivingToPickup(
                        progress = progress,
                        currentLocation = latLng,
                        pickupLocation = RouteCoordinates.pickupLocation
                    )
                    delay(200)
                }
                handleEvent(RideEvent.ArrivedAtPickup)
            } catch (e: Exception) {
                handleError(e)
            }
        }
    }

    private fun simulateDrivingToDestination() {
        viewModelScope.launch {
            try {
                val route = RouteCoordinates.getRouteToDestination()

                route.forEachIndexed { index, latLng ->
                    val progress = index.toFloat() / route.size
                    _rideState.value = RideState.DrivingToDestination(
                        progress = progress,
                        currentLocation = latLng,
                        destinationLocation = RouteCoordinates.destinationLocation
                    )

                    delay(200)
                }
                handleEvent(RideEvent.ArrivedAtDestination)

            } catch (e: Exception) {
                handleError(e)
            }
        }
    }

    fun onMapLoaded() {
        _isMapLoaded.value = true
    }

    fun onMapError(error: String) {
        _rideState.value = RideState.Error(
            "Map failed to load: $error",
            ErrorType.MAP_ERROR
        )
    }

    private fun handleError(error: Throwable) {
        _rideState.value = RideState.Error(
            error.message ?: "Unknown error occurred",
            ErrorType.UNKNOWN
        )
    }


}