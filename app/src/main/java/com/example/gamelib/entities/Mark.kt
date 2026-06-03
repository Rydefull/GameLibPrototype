package com.example.gamelib.entities

import com.example.gamelib.R
import androidx.room.TypeConverter

enum class Mark(val img:Int) {
    None(R.drawable.none),
    Good(R.drawable.thumbup),
    Bad(R.drawable.thumbsdown),
}
