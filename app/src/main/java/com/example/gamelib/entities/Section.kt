package com.example.gamelib.entities

import com.example.gamelib.genId
import androidx.room.Entity
import androidx.room.PrimaryKey

class Section(
    var id: String = genId(),
    var name: String = "Section",
    var img: String = ""
) {
    var gameList: MutableList<GameItem> = mutableListOf<GameItem>()

    fun change(newName: String, newImg: String) {
        this.name = newName
        this.img = newImg
    }
}

val Section.gameCount
    get() = gameList.size