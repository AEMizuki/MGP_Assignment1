package com.example.mgpa1.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mgpa1.api.GameRepository
import com.example.mgpa1.api.GamesResponse
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed interface BrowserUiState {
    data object Loading : BrowserUiState
    data class Ready(val games: GamesResponse) : BrowserUiState
    data class Failed(val message: String) : BrowserUiState
}

class BrowserViewModel(
    private val repository: GameRepository = GameRepository()
) : ViewModel() {
    private val _state = MutableStateFlow<BrowserUiState>(BrowserUiState.Loading)
    val state: StateFlow<BrowserUiState> = _state

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            _state.value = BrowserUiState.Loading

            try {
                _state.value = BrowserUiState.Ready(repository.fetchGames())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _state.value = BrowserUiState.Failed(
                    "No connection. Check your network and try again."
                )
            }
        }
    }
}
