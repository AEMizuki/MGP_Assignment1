package com.example.mgpa1.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mgpa1.ui.api.GameRepository
import com.example.mgpa1.ui.api.GamesResponse
import com.example.mgpa1.ui.api.HttpStatusException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import org.json.JSONException
import java.io.IOException
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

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
            } catch (e: SocketTimeoutException) {
                _state.value = BrowserUiState.Failed(
                    "The server took too long to respond. Please try again."
                )
            } catch (e: UnknownHostException) {
                _state.value = BrowserUiState.Failed(
                    "No internet connection. Check your network and try again."
                )
            } catch (e: ConnectException) {
                _state.value = BrowserUiState.Failed(
                    "Could not reach the server. Check your connection and try again."
                )
            } catch (e: HttpStatusException) {
                _state.value = BrowserUiState.Failed(
                    if (e.statusCode in 400..499) {
                        "We couldn't find the games you're looking for. Please try again."
                    } else {
                        "The server is having a problem. Please try again."
                    }
                )
            } catch (e: IOException) {
                _state.value = BrowserUiState.Failed(
                    "Something went wrong while loading games. Please try again."
                )
            } catch (e: JSONException) {
                _state.value = BrowserUiState.Failed(
                    "The server sent an unexpected response. Please try again."
                )
            } catch (e: Exception) {
                _state.value = BrowserUiState.Failed(
                    "Something went wrong. Please try again."
                )
            }
        }
    }
}
