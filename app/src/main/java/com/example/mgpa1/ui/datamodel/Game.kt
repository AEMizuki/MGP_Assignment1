package com.example.mgpa1.model

data class Game(
    val id: String,
    val title: String,
    val genre: String,
    val rating: Double,
    val price: String,
    val description: String,
    val imageUrls: List<String> = emptyList()
)

object SampleGames {
    val phigros = Game(
        id = "phigros",
        title = "Phigros",
        genre = "Rhythm",
        rating = 9.9,
        price = "Free",
        description = "Phigros is a laneless rhythm game featuring dynamic judgement lines and curated electronic music tracks. Tap, hold, and flick through challenging charts as the playfield itself moves to the beat."
    )

    val minecraft = Game(
        id = "minecraft",
        title = "Minecraft",
        genre = "Sandbox",
        rating = 9.7,
        price = "$29.99",
        description = "Build, explore, and survive in a blocky open world. Gather resources, craft tools, and create anything you can imagine alone or with friends."
    )

    val roblox = Game(
        id = "roblox",
        title = "Roblox",
        genre = "Sandbox",
        rating = 8.5,
        price = "Free",
        description = "A platform where millions of people create and play experiences together. Jump into user-created games across every genre imaginable."
    )

    val astrodx = Game(
        id = "astrodx",
        title = "AstroDX",
        genre = "Rhythm",
        rating = 7.4,
        price = "Free",
        description = "A fan-made rhythm game inspired by arcade-style note charts. Play custom songs and test your timing with fast-paced patterns."
    )

    val genshin = Game(
        id = "genshin",
        title = "Genshin",
        genre = "Action RPG",
        rating = 5.0,
        price = "Free",
        description = "Explore the open world of Teyvat, collect characters, and uncover elemental mysteries through story quests and real-time combat."
    )

    val wuwa = Game(
        id = "wuwa",
        title = "Wuthering Waves",
        genre = "Action RPG",
        rating = 9.4,
        price = "Free",
        description = "An open-world action RPG with fast combat and exploration. Awaken as Rover and recruit Resonators to uncover the secrets of a changed world."
    )

    val endfield = Game(
        id = "endfield",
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

    fun byId(id: String?): Game? = all.firstOrNull { it.id == id }
}