package com.deaelum.android.lincride.domain.repository

import com.deaelum.android.lincride.domain.data.Passenger
import kotlinx.coroutines.flow.Flow

interface Repository {
    suspend fun getPassengers(): Result<List<Passenger>>
    fun observeNetworkState(): Flow<Boolean>
}