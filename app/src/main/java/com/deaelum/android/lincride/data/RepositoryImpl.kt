package com.deaelum.android.lincride.data

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import com.deaelum.android.lincride.R
import com.deaelum.android.lincride.domain.data.Passenger
import com.deaelum.android.lincride.domain.repository.Repository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RepositoryImpl @Inject constructor(): Repository {
    override suspend fun getPassengers(): Result<List<Passenger>> {
        return try {
            Result.success(
                listOf(
                    Passenger(
                        "Tony Gabriel",
                        "4.7",
                        "Ladipo Oluwole Street",
                        true),
                    Passenger(
                        name = "Nneka Chukwu",
                        rating = "4.2",
                        pickupPoint = "Adetokumbo Ademola Street",
                        isVerified = true),
                )
            )

        }catch (e: Exception){
            Result.failure(e)
        }
    }

    override fun observeNetworkState(): Flow<Boolean> = flow {
        emit(true)
        delay(5000)
    }
}