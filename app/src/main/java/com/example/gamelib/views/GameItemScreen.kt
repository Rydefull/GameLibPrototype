package com.example.gamelib.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.gamelib.R
import com.example.gamelib.entities.*
import com.example.gamelib.ui.theme.Black
import com.example.gamelib.ui.theme.White

@Composable
fun GameItemScreen(sectionName: String, game: GameItem, navController: NavHostController) {
    Scaffold(
        containerColor = White,
        topBar = gameItemCTopBar(game.name, sectionName),
        bottomBar = defaultBottomAppBar(
            left = { ArrowBack(navController) },
            right = { Edit() }
        )
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 20.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.Top
        ) {
            Row(
                modifier = Modifier
                    .height(190.dp)
                    .fillMaxWidth()
            ) {
                Image(
                    painter = painterResource(R.drawable.gameicon),
                    contentDescription = "GameIcon",
                    modifier = Modifier
                        .fillMaxHeight()
                        .width(150.dp),
                    contentScale = ContentScale.Crop
                )
                Column(
                    modifier = Modifier
                        .padding(start = 20.dp)
                        .fillMaxWidth()
                ) {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column {
                            Text(text = "${game.hours} h.", fontSize = 15.sp, color = Black)
                            Text(text = "${game.price} $", fontSize = 15.sp, color = Black)
                        }
                        Image(
                            painter = painterResource(game.mark.img),
                            contentDescription = "Mark",
                            modifier = Modifier.size(47.dp),
                            contentScale = ContentScale.Fit,
                        )
                    }
                    Spacer(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(top = 20.dp)
                        //.border(1.dp, Black)
                    )
                }
            }
            Text(
                text = game.description,
                fontSize = 20.sp,
                color = Black,
                modifier = Modifier
                    .padding(top = 20.dp)
                    .fillMaxSize()
            )
        }
    }
}

