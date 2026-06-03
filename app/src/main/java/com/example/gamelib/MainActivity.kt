package com.example.gamelib

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gamelib.ui.theme.GameLibTheme
import com.example.gamelib.views.GameAddScreen
import com.example.gamelib.views.GameItemScreen
import com.example.gamelib.views.GamesScreen
import com.example.gamelib.views.SectionAddScreen
import com.example.gamelib.views.SectionsScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()

            GameLibTheme {
                NavHost(navController = navController, startDestination = "SectionsScreen"){
                    composable("SectionsScreen") {
                        SectionsScreen(sections,navController)
                    }
                    composable("GamesScreen" + "/{sectionId}") {
                            stackEntry ->

                        val sectionId = stackEntry.arguments?.getString("sectionId")
                        val section = sections.find{it.id==sectionId}

                        GamesScreen(sectionId!!, section!!.name, section.gameList, navController)
                    }
                    composable("GameItemScreen"+"/{sectionId}"+"/{gameItemId}") {
                            stackEntry ->

                        val sectionId = stackEntry.arguments?.getString("sectionId")
                        val section = sections.find{it.id==sectionId}
                        val gameItemId = stackEntry.arguments?.getString("gameItemId")
                        val game = section!!.gameList.find { it.id==gameItemId }

                        GameItemScreen(section.name, game!!, navController)
                    }
                    composable("SectionAddScreen") {
                        SectionAddScreen(navController)
                    }
                    composable("GameAddScreen"+"/{sectionId}") {
                            stackEntry ->

                        val sectionId = stackEntry.arguments?.getString("sectionId")

                        GameAddScreen(sectionId!!, navController)
                    }
                }
            }
        }

    }
}

fun genId() = "${System.currentTimeMillis()}_${(1000..9999).random()}"
