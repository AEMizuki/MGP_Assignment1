package com.example.mgpa1.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.*

class CollectionViewModel : ViewModel() {
    private val gameIDList = mutableStateOf<List<Int>>(emptyList())
    val gameIDs: State<List<Int>> = gameIDList

    fun addGame(gameID: Int) {
        if (!gameIDList.value.contains(gameID)) {
            gameIDList.value += gameID
        }
    }

    fun removeGame(gameID: Int) {
        if (gameIDList.value.contains(gameID)) {
            gameIDList.value -= gameID
        }
    }
}