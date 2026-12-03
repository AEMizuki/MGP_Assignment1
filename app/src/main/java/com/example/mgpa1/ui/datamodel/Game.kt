package com.example.mgpa1.ui.datamodel

data class Game(
    val id: Int,
    val title: String,
    val genre: String,
    val rating: Double,
    val price: String,
    val description: String,
    val imageUrls: List<String> = emptyList()
)

object SampleGames {
    val phigros = Game(
        id = 1,
        title = "Phigros",
        genre = "Rhythm",
        rating = 9.9,
        price = "Free",
        description = "Phigros is a laneless rhythm game featuring dynamic judgement lines and curated electronic music tracks. Tap, hold, and flick through challenging charts as the playfield itself moves to the beat."
    )

    val minecraft = Game(
        id = 2,
        title = "Minecraft",
        genre = "Sandbox",
        rating = 9.7,
        price = "$29.99",
        description = "Build, explore, and survive in a blocky open world. Gather resources, craft tools, and create anything you can imagine alone or with friends."
    )

    val roblox = Game(
        id = 3,
        title = "Roblox",
        genre = "Sandbox",
        rating = 8.5,
        price = "Free",
        description = "A platform where millions of people create and play experiences together. Jump into user-created games across every genre imaginable."
    )

    val astrodx = Game(
        id = 4,
        title = "AstroDX",
        genre = "Rhythm",
        rating = 7.4,
        price = "Free",
        description = "A fan-made rhythm game inspired by arcade-style note charts. Play custom songs and test your timing with fast-paced patterns."
    )

    val genshin = Game(
        id = 5,
        title = "Genshin",
        genre = "Action RPG",
        rating = 5.0,
        price = "Free",
        description = "Explore the open world of Teyvat, collect characters, and uncover elemental mysteries through story quests and real-time combat."
    )

    val wuwa = Game(
        id = 6,
        title = "Wuthering Waves",
        genre = "Action RPG",
        rating = 9.4,
        price = "Free",
        description = "An open-world action RPG with fast combat and exploration. Awaken as Rover and recruit Resonators to uncover the secrets of a changed world."
    )

    val endfield = Game(
        id = 7,
        title = "Arknights: Endfield",
        genre = "Action RPG",
        rating = 9.0,
        price = "Free",
        description = "Lead a team of operators on a frontier planet. Combine real-time combat with strategic base building and resource management."
    )

    val featured = listOf(phigros)
    val popular = listOf(minecraft, roblox, astrodx)
    val recent = listOf(genshin, wuwa, endfield)

    val all = (featured + popular + recent).distinctBy { it.id }

    fun byId(id: Int?): Game? = all.firstOrNull { it.id == id }
}

object CollectionGames {
    val hollowKnight = Game(
        id = 8,
        title = "Hollow Knight",
        genre = "2D Platformer",
        rating = 8.4,
        price = "$14.99",
        description = "A challenging 2D action-adventure through a vast, ruined kingdom of insects and heroes."
    )

    val celeste = Game(
        id = 9,
        title = "Celeste",
        genre = "2D Platformer",
        rating = 6.8,
        price = "$19.99",
        description = "Help Madeline survive her inner demons on her journey to the top of Celeste Mountain."
    )

    val geometryDash = Game(
        id = 10,
        title = "Geometry Dash",
        genre = "Rhythm",
        rating = 7.4,
        price = "$1.99",
        description = "Jump and fly your way through danger in this rhythm-based action platformer."
    )

    val arcaea = Game(
        id = 11,
        title = "Arcaea",
        genre = "Rhythm",
        rating = 8.6,
        price = "Free",
        description = "A new dimension of rhythm game where you touch, hold, and slide through musical arcs."
    )

    val silverPalace = Game(
        id = 12,
        title = "Silver Palace",
        genre = "Action RPG",
        rating = 5.0,
        price = "Free",
        description = "An action RPG set in a Victorian-inspired metropolis filled with mystery and combat."
    )

    val arknights = Game(
        id = 13,
        title = "Arknights",
        genre = "Idle TD",
        rating = 7.0,
        price = "Free",
        description = "A tactical tower defense game where you deploy operators to defend against waves of enemies."
    )

    val completed = listOf(hollowKnight, celeste)
    val ongoing = listOf(geometryDash, arcaea)
    val owned = listOf(silverPalace, arknights)

    val all = completed + ongoing + owned

    fun byId(id: Int?): Game? = all.firstOrNull { it.id == id }
}
