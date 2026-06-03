package com.example.gamelib.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.gamelib.entities.Section
import com.example.gamelib.sections
import com.example.gamelib.ui.theme.Black
import com.example.gamelib.ui.theme.Grey
import com.example.gamelib.ui.theme.LightGrey
import com.example.gamelib.ui.theme.White

@Composable
fun SectionAddScreen(navController: NavHostController) {
    val sectionName = remember { mutableStateOf("") }

    Scaffold(
        containerColor = White,
        topBar = editCTopBar(navController, "Section Add"),
        bottomBar = defaultBottomAppBar(
            center = {
                Check(navController = navController) {
                    sections.add(Section(name = sectionName.value))
                    navController.navigate("SectionsScreen") {
                        popUpTo("SectionsScreen") {

                            inclusive = true
                        }
                    }
                }
            }
        )
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.Top
        ) {
            OutlinedTextField(
                value = sectionName.value,
                onValueChange = { sectionName.value = it },
                label = { Text("Section Name") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedTextColor = Black,
                    unfocusedTextColor = Black,
                    focusedLabelColor = Grey,
                    unfocusedLabelColor = Black,
                    cursorColor = Black,
                    focusedContainerColor = White,
                    unfocusedContainerColor = White,
                    disabledContainerColor = White,
                    focusedIndicatorColor = Black,
                    unfocusedIndicatorColor = LightGrey
                )
            )
        }
    }
}