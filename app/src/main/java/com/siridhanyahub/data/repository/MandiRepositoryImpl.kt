package com.siridhanyahub.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.siridhanyahub.domain.model.MandiPrice
import com.siridhanyahub.domain.repository.MandiRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class MandiRepositoryImpl @Inject constructor() : MandiRepository {

    override fun getMandiPrices(): Flow<List<MandiPrice>> = flow {
        val mockPrices = listOf(
            MandiPrice("1", "Ragi", "Bangalore Market", 3200.0, "up"),
            MandiPrice("2", "Navane", "Mysore Market", 4500.0, "stable"),
            MandiPrice("3", "Sajje", "Hubli Market", 2800.0, "down"),
            MandiPrice("4", "Baragu", "Dharwad Market", 5200.0, "up"),
            MandiPrice("5", "Korale", "Tumkur Market", 6000.0, "stable")
        )
        emit(mockPrices)
    }

    override fun searchMandiPrices(query: String): Flow<List<MandiPrice>> = flow {
        val mockPrices = listOf(
            MandiPrice("1", "Ragi", "Bangalore Market", 3200.0, "up"),
            MandiPrice("2", "Navane", "Mysore Market", 4500.0, "stable")
        ).filter { it.milletName.contains(query, ignoreCase = true) }
        emit(mockPrices)
    }
}
