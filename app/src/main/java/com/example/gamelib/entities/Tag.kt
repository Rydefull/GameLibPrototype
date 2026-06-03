package com.example.gamelib.entities

import com.example.gamelib.genId

class Tag(var id:String= genId(), var name:String, var color:String) {
    fun change(newName: String,newColor: String){
        this.name = newName
        this.color = newColor
    }
}