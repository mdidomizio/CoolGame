package com.example.coolgame.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.coolgame.R
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun FeedKittyScreen(
    onClickOne: () -> Unit,
    modifier: Modifier = Modifier
) {
    var hasBeenFed by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    var resetJob by remember { mutableStateOf<Job?>(null) }
    val namesList = listOf("Fluffy", "Whiskers", "Mittens", "Shadow", "Admiral snuggle pants III")
    var kittyName by remember { mutableStateOf(namesList[0]) }
    var isNameSection by remember { mutableStateOf(true) }
    val cucumberButton = ButtonUiState("Cucumber", false)
    val fishButton = ButtonUiState("Fish", true)
    val aubergineButton = ButtonUiState("Aubergine", false)
    val meatballsButton = ButtonUiState("Meatballs", true)
    var index by remember { mutableIntStateOf(0) }
    val buttonsListZero: List<ButtonUiState> = listOf(
        cucumberButton,
        fishButton,
    )
    val buttonsListOne: List<ButtonUiState> = listOf(
        cucumberButton,
        fishButton,
        meatballsButton,
        aubergineButton
    )
    val listOfLists = listOf(buttonsListZero, buttonsListOne)

    var isPositive by remember { mutableStateOf(false) }

    Text(
        text = "Feed your kitty",
        style = MaterialTheme.typography.headlineLarge,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center,
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(24.dp),
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,

        ) {

        if (isNameSection) {

            Text(
                text = "name the cat"
            )

            Text(
                text = kittyName
            )

            Button(
                onClick = { kittyName = namesList.random() }
            ) {
                Text("New name")
            }

            Image(
                painter = painterResource(id = R.drawable.cat),
                contentDescription = "Kitty",
                //modifier = Modifier.align(alignment = Alignment.Center)
            )

            Button(
                onClick = { isNameSection = false }
            ) {
                Text("start the game")
            }
        } else {
            Image(
                painter = painterResource(id = R.drawable.cat),
                contentDescription = "Kitty",

            )

            Text(
                text = if (hasBeenFed) {
                    "Kitty has been fed!"
                } else ""
            )
            if (hasBeenFed) {
                Text(
                    text = if (isPositive) {
                        "Nyam!"
                    } else {
                        "Bleah"
                    },
                    color = if (isPositive) {
                        Color.Green
                    } else {
                        Color.Red
                    }
                )
            }
            if (hasBeenFed) {
                return
            } else {

                Text("what would you feed your kitty with?")

                //todo instead of a colum, create agrid for buttons 2 X 2 looking
                //todo extract the button logic in a FoodButton composable
                //todo define a background color for foodbuttons:
                // at the beginning they will be green or red but later they will be grey
                //todo

                Column (
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOfLists[index].forEach{
                        Button(
                            onClick = {
                                onClickOne()
                                hasBeenFed = true
                                isPositive = it.isPositive
                                resetJob?.cancel()
                                resetJob = scope.launch {
                                    delay(3000)
                                    hasBeenFed = false
                                }
                                index++
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(text = it.title)
                        }
                    }
                }
            }
        }
    }
}