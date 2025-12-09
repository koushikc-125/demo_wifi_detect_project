package com.example.wifistrength.feature.homeScreen.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wifistrength.feature.homeScreen.domain.repo.WifiRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeScreenViewModel(
    private val wifiRepository: WifiRepository,
) : ViewModel() {
    private val _state = MutableStateFlow(HomeScreenUiState())
    val state = _state
        .onStart {
            observeAllNetworks()
            observeCurrentNetwork()
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            _state.value
        )

    fun onAction(action: HomeScreenAction) {
        when (action) {
            is HomeScreenAction.OnItemClick -> {
                Log.d("HomeScreenViewModel", "Network clicked: ${action.wifiNetwork}")
            }

            is HomeScreenAction.OnRefresh -> {

            }
        }
    }

    private fun observeCurrentNetwork() = viewModelScope.launch {
        wifiRepository
            .getCurrentNetwork()
            .collect { name ->
                _state.update {
                    it.copy(
                        wifiName = name
                    )
                }
            }
    }
    private fun observeAllNetworks() = viewModelScope.launch {
        wifiRepository
            .getAllNetworks()
            .collect { items ->
                Log.d("item","$items")
                _state.update {
                    it.copy(
                        networks = items
                    )
                }
            }
    }

    override fun onCleared() {
        super.onCleared()
        wifiRepository.stopMonitoring()
    }
}