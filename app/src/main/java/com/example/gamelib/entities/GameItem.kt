package com.example.gamelib.entities

import com.example.gamelib.genId
import com.example.gamelib.entities.Mark.*
import androidx.room.Entity
import androidx.room.PrimaryKey


class GameItem(
    var id: String = genId(),
    var name: String,
    var description: String = "",
    var mark: Mark = None,
    var sectionName: String,
    var img: String = "",
    var tags: MutableList<String> = mutableListOf<String>(),
    var hours: Double = 0.0,
    var price: Double = 0.0,
) {
    override fun toString(): String {
        return name
    }

    fun change(
        newName: String,
        newDescription: String,
        newMark: Mark,
        newSectionName: String,
        newImg: String,
        newTags: MutableList<String>,
        newHours: Double,
        newPrice: Double,
    ) {
        name = newName
        description = newDescription
        mark = newMark
        sectionName = newSectionName
        img = newImg
        tags = newTags
        hours = newHours
        price = newPrice
    }
}


val testGame = GameItem(
    name = "Big Test GameBigBIGBIGBIGIBIIBIGIBIBIGIB",
    description = "Description Lorem Ipsum is simply dummy text of the printing and typesetting industry. Lorem Ipsum has be en the industry's standard dummy text ever since the 1500s, when an unknown printer took a galley of type and scrambled it to make a type specimen book. It has survived not only five centuries      ",
    mark = Good,
    sectionName = "Прошёл",
    hours = 10.0,
    price = 10.0
)
val testGame2 = GameItem(
    name = "Big Test GameBigBIGBIGBIGIBIIBIGIBIBIGIB",
    description = "Description Lorem Ipsum is simply dummy text of the printing and typesetting industry. Lorem Ipsum has be en the industry's standard dummy text ever since the 1500s, when an unknown printer took a galley of type and scrambled it to make a type specimen book. It has survived not only five centuries      ",
    mark = None,
    sectionName = "Прошёл",
    hours = 10.0,
    price = 10.0
)
