package com.example.mgpa1.ui.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class CollectionViewModel : ViewModel() {
    private val _gameIDs = MutableStateFlow<List<Int>>(emptyList()) // list of game IDs for collection
    val gameIDs: StateFlow<List<Int>> = _gameIDs

    fun addGame(gameID: Int) {
        if (!_gameIDs.value.contains(gameID)) { // if list doesn't contain the id of the game yet, add to collection
            _gameIDs.value += gameID
        }
    }

    fun removeGame(gameID: Int) { // literally the opposite
        if (_gameIDs.value.contains(gameID)) {
            _gameIDs.value -= gameID
        }
    }
}
