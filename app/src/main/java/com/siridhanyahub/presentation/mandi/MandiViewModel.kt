package com.siridhanyahub.presentation.mandi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.siridhanyahub.domain.model.MandiPrice
import com.siridhanyahub.domain.repository.MandiRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MandiViewModel @Inject constructor(
    private val mandiRepository: MandiRepository
) : ViewModel() {

    private val _mandiPrices = MutableStateFlow<List<MandiPrice>>(emptyList())
    val mandiPrices = _mandiPrices.asStateFlow()

    init {
        fetchMandiPrices()
    }

    private fun fetchMandiPrices() {
        viewModelScope.launch {
            mandiRepository.getMandiPrices().collectLatest { prices ->
                _mandiPrices.value = prices
            }
        }
    }
}
