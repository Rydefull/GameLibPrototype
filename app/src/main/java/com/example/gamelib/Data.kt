package com.example.gamelib

import com.example.gamelib.entities.*

var sections = mutableListOf<Section>(
    Section(name = "Прошёл").apply { gameList += testGame; gameList += testGame2; gameList += testGame; gameList += testGame;gameList += testGame },
    Section(name = "Хочу пройти")
)