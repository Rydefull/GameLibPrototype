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
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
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
fun GamesScreen(
    sectionId: String,
    sectionName: String,
    games: List<GameItem>,
    navController: NavHostController
) {
    Scaffold(
        containerColor = White,
        topBar = defaultCTopBar(sectionName),
        bottomBar = defaultBottomAppBar(
            left = { ArrowBack(navController) },
            center = { Add(navController, "GameAddScreen" + "/${sectionId}") },
            right = { Edit() }
        )
    ) { innerPadding ->
        LazyColumn(
            contentPadding = innerPadding,
            verticalArrangement = Arrangement.spacedBy(0.dp),
            modifier = Modifier
                .padding(horizontal = 0.dp, vertical = 0.dp)
                .fillMaxSize()
        ) {
            items(games) { game ->
                GameCard(sectionId, game, navController)
            }
        }
    }
}

@Composable
fun GameCard(sectionId: String, game: GameItem, navController: NavHostController) {
    Card(
        elevation = CardDefaults.cardElevation(
            defaultElevation = 20.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = White,
        ),
        shape = RectangleShape,
        modifier = Modifier
            .fillMaxWidth()
            .height(188.25.dp),
        onClick = { navController.navigate("GameItemScreen/${sectionId}/${game.id}") }
    ) {
        Row(modifier = Modifier.height(187.25.dp)) {
            Image(
                painter = painterResource(R.drawable.gameicon),
                contentDescription = "GameIcon",
                modifier = Modifier
                    .fillMaxHeight()
                    .width(137.33.dp),
                contentScale = ContentScale.Crop
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 10.dp),
            ) {
                Text(
                    game.name,
                    modifier = Modifier
                        .height(47.06.dp)
                        .wrapContentSize(Alignment.Center),
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = Black
                )
                Text(
                    game.description,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(94.12.dp),
                    fontSize = 15.sp,
                    overflow = TextOverflow.Ellipsis,
                    color = Black
                )
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Image(
                        painter = painterResource(game.mark.img),
                        contentDescription = "Mark",
                        modifier = Modifier.size(30.dp),
                        contentScale = ContentScale.Fit,
                    )
                    Spacer(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(start = 10.dp)
                        //.border(1.dp, Black)
                    )
                }
            }
        }
        HorizontalDivider(
            color = Black,
        )
    }
}

