package com.example.mgpa1.ui.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class CollectionViewModel : ViewModel() {
    private val _gameIDs = MutableStateFlow<List<Int>>(emptyList())
    val gameIDs: StateFlow<List<Int>> = _gameIDs

    fun addGame(gameID: Int) {
        if (!_gameIDs.value.contains(gameID)) {
            _gameIDs.value = _gameIDs.value + gameID
        }
    }

    fun removeGame(gameID: Int) {
        if (_gameIDs.value.contains(gameID)) {
            _gameIDs.value = _gameIDs.value - gameID
        }
    }
}
