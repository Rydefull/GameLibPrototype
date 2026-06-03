package com.example.gamelib.entities

import com.example.gamelib.genId

class Profile(var id:String= genId(), var name:String, var email:String, var img:String) {
    fun change(newName: String, newEmail:String, newImg: String){
        this.name = newName
        this.email = newEmail
        this.img = newImg
    }
}