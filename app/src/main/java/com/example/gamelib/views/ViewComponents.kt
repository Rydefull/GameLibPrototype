package com.example.gamelib.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import com.example.gamelib.ui.theme.Black
import com.example.gamelib.ui.theme.White
import androidx.navigation.NavHostController
import androidx.compose.material3.BottomAppBar
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Edit
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.example.gamelib.entities.Section
import com.example.gamelib.sections

//Colors

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun defaultTopAppBarColors() =
    topAppBarColors(
        containerColor = White,
        titleContentColor = Black,
    )

//Small Elements

@Composable
fun DefaultSpacer() =
    Spacer(
        modifier = Modifier.fillMaxSize()
    )


@Composable
fun DefaultTitle(title: String) =
    Text(
        textAlign = TextAlign.Center,
        text = title,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = Modifier.fillMaxWidth()
    )

@Composable
fun AdditionalTitle(additionalTitle: String) =
    Text(
        textAlign = TextAlign.Center,
        text = additionalTitle,
        fontSize = 15.sp,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = Modifier.fillMaxWidth()
    )

@Composable
fun Menu() =
    IconButton(onClick = { /* Menu action */ }) {
        Icon(Icons.Default.Menu, contentDescription = "Menu", tint = Black)
    }


@Composable
fun Search() =
    IconButton(onClick = { /* Search action */ }) {
        Icon(Icons.Default.Search, contentDescription = "Search", tint = Black)
    }

@Composable
fun ArrowBack(navController: NavHostController) =
    IconButton(onClick = { navController.popBackStack() }) {
        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "ArrowBack", tint = Black)
    }

@Composable
fun Edit() =
    IconButton(
        onClick = { /* Edit action */ },
    ) {
        Icon(Icons.Default.Edit, contentDescription = "Edit")
    }

@Composable
fun Add(navController: NavHostController, navPath: String) =
    IconButton(
        onClick = { navController.navigate(navPath) }
    ) {
        Icon(
            Icons.Default.AddCircle,
            contentDescription = "Add",
            modifier = Modifier.size(80.dp)
        )
    }

@Composable
fun Check(navController: NavHostController, onClick: () -> Unit) {
    IconButton(
        onClick = onClick
    ) {
        Icon(
            Icons.Default.Check,
            contentDescription = "Check",
            modifier = Modifier.size(80.dp)
        )
    }
}


//Center Aligned Top App Bars

@OptIn(ExperimentalMaterial3Api::class)
fun defaultCTopBar(title: String) = @Composable {
    CenterAlignedTopAppBar(
        colors = defaultTopAppBarColors(),
        title = { DefaultTitle(title) },
        navigationIcon = { Menu() },
        actions = {
            Search()
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
fun editCTopBar(navController: NavHostController, title: String) = @Composable {
    CenterAlignedTopAppBar(
        colors = defaultTopAppBarColors(),
        title = { DefaultTitle(title) },
        navigationIcon = { ArrowBack(navController) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
fun gameItemCTopBar(title: String, sectionName: String) = @Composable {
    CenterAlignedTopAppBar(
        colors = defaultTopAppBarColors(),
        title = {
            Column {
                DefaultTitle(title)
                AdditionalTitle(sectionName)
            }
        },
        navigationIcon = { Menu() },
        actions = {
            Search()
        }
    )
}

//Bottom App Bars

fun defaultBottomAppBar(
    left: @Composable () -> Unit = {},
    center: @Composable () -> Unit = {},
    right: @Composable () -> Unit = {}
) = @Composable {
    BottomAppBar(
        containerColor = White,
        contentColor = Black,
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.weight(1f)
        ) {
            left()
        }
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.weight(1f)
        ) {
            center()
        }
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.weight(1f)
        ) {
            right()
        }
    }
}