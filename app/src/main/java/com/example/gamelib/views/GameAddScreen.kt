package com.example.gamelib.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.foundation.layout.Box
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.gamelib.R
import com.example.gamelib.entities.*
import com.example.gamelib.sections
import com.example.gamelib.ui.theme.Black
import com.example.gamelib.ui.theme.Grey
import com.example.gamelib.ui.theme.LightGrey
import com.example.gamelib.ui.theme.White
import com.example.gamelib.ui.theme.WhiteT

@Composable
fun GameAddScreen(sectionId:String, navController: NavHostController) {
    val gameName = remember{ mutableStateOf("") }
    val selected = remember { mutableStateOf(0) }
    val hours = remember { mutableStateOf("") }
    val price = remember { mutableStateOf("") }
    val description = remember { mutableStateOf("") }
    val selectedId = remember { mutableStateOf(sections[0].id) }

    val imageOptions = listOf(
        R.drawable.none,
        R.drawable.thumbup,
        R.drawable.thumbsdown
    )

    Scaffold(
        containerColor = White,
        topBar = editCTopBar(navController,"Game Add"),
        bottomBar = defaultBottomAppBar(
            center = {
                Check(navController) {
                    sections.find(predicate = {it.id==selectedId.value})!!.gameList.add(
                        GameItem(
                            name = gameName.value,
                            description = description.value,
                            mark = Mark.entries[selected.value] ,
                            sectionName = sections.find { it.id==selectedId.value }!!.name,
                            hours = hours.value.toDoubleOrNull()?:0.0,
                            price = price.value.toDoubleOrNull()?:0.0
                        )
                    )
                    navController.navigate("SectionsScreen"){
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
                Column(modifier = Modifier
                    .padding(start = 20.dp)
                    .fillMaxWidth()) {
                    TextField(
                        value = gameName.value,
                        onValueChange = { gameName.value = it },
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
                    CircleImageSelector(
                        options = imageOptions,
                        selectedIndex = selected.value,
                        onSelect = { selected.value = it }
                    )
                    Spacer(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(top = 20.dp)
                            //.border(1.dp, Black)
                            .height(38.dp)
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(20.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {

                    }

                }

            }
            OutlinedTextField(
                value = hours.value,
                onValueChange = { newValueString: String ->
                    hours.value = newValueString
                },
                label = { Text(text = "Hours") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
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
            OutlinedTextField(
                value = price.value,
                onValueChange = { newValueString: String ->
                    price.value = newValueString
                },
                label = { Text("Price") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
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
            SectionDropdown(
                sections = sections,
                selectedId = selectedId.value,
                onSelect = { selectedId.value = it }
            )
            OutlinedTextField(
                value = description.value,
                onValueChange = { newValueString: String ->
                    description.value = newValueString
                },
                label = { Text("Description") },
                modifier = Modifier.fillMaxSize(),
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
            /*Text(
                text = game.description,
                fontSize = 20.sp,
                color = Black,
                modifier = Modifier.padding(top=20.dp).fillMaxSize())*/
        }
    }
}

@Composable
fun CircleImageSelector(
    options: List<Int>, // список resId изображений
    selectedIndex: Int,
    onSelect: (Int) -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        options.forEachIndexed { index, resId ->
            val borderColor = if (index == selectedIndex) Black else WhiteT

            Image(
                painter = painterResource(id = resId),
                contentDescription = "Option $index",
                modifier = Modifier
                    .size(47.dp)
                    .border(3.dp, borderColor, shape = CircleShape)
                    .clickable { onSelect(index) }
            )
        }
    }
}

@Composable
fun SectionDropdown(
    sections: List<Section>,
    selectedId: String,
    onSelect: (String) -> Unit
) {
    val expanded = remember { mutableStateOf(false) }
    val selected = sections.find { it.id == selectedId } ?: sections.firstOrNull()

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(41.dp)
            .padding(top = 20.dp)
            .background(White)
            .clickable { expanded.value = !expanded.value }
            //.padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.Start
        ) {
            Text(
                text = selected?.name ?: "Select section",
                color = Black
            )
            Icon(
                imageVector = Icons.Default.ArrowDropDown,
                contentDescription = null,
                tint = Black
            )
        }

        DropdownMenu(
            expanded = expanded.value,
            onDismissRequest = { expanded.value = false }
        ) {
            sections.forEach { section ->
                DropdownMenuItem(
                    text = { Text(section.name) },
                    onClick = {
                        onSelect(section.id)
                        expanded.value = false
                    }
                )
            }
        }
    }
}


