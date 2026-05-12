package com.siridhanyahub.domain.repository

import com.siridhanyahub.domain.model.MandiPrice
import kotlinx.coroutines.flow.Flow

interface MandiRepository {
    fun getMandiPrices(): Flow<List<MandiPrice>>
    fun searchMandiPrices(query: String): Flow<List<MandiPrice>>
}
