package com.example.mgpa1.ui.api

import com.example.mgpa1.ui.datamodel.Game

data class GamesResponse(
    val featured: List<Game> = emptyList(),
    val popular: List<Game> = emptyList(),
    val recent: List<Game> = emptyList()
) {
    val all: List<Game> = (featured + popular + recent).distinctBy { it.id } // combine the different categories into one long list

    fun byId(id: Int?): Game? = all.firstOrNull { it.id == id } // discard all repeat IDs
}
