package com.test.pixlettershelper

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.test.pixlettershelper.data.LetterRepository
import com.test.pixlettershelper.model.DotState
import com.test.pixlettershelper.model.PixelLetter

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            PixelLettersApp()
        }
    }
}

private fun doesLetterMatch(
    letter: PixelLetter,
    globalPattern: Array<Array<DotState>>
): Boolean {
    for (row in 0 until 7) {
        for (col in 0 until 5) {
            val globalState = globalPattern[row][col]
            val letterState = letter.pattern[row][col]

            if (globalState == DotState.YES && letterState != DotState.YES) {
                return false
            }
            if (globalState == DotState.NO && letterState != DotState.NO) {
                return false
            }
        }
    }
    return true
}

@Composable
fun PixelBlock(state: DotState, onClick: () -> Unit) {
    val color = when (state) {
        DotState.YES -> Color.Green
        DotState.NO -> Color.Red
        DotState.UNKNOWN -> Color.LightGray
    }

    Box(
        modifier = Modifier
            .size(40.dp)
            .padding(2.dp)
            .background(color)
            .clickable { onClick() }
    )
}

@Composable
fun PixelGrid(pattern: Array<Array<DotState>>, onPixelClick: (row: Int, col: Int) -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(16.dp)
    ) {
        for (row in 0 until 7) {
            Row {
                for (col in 0 until 5) {
                    PixelBlock(
                        state = pattern[row][col],
                        onClick = { onPixelClick(row, col) }
                    )
                }
            }
        }
    }
}

@Composable
fun PixelLettersApp() {
    var gridPattern by remember {
        mutableStateOf(Array(7) { Array(5) { DotState.UNKNOWN } })
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        PixelGrid(
            pattern = gridPattern,
            onPixelClick = { clickedRow, clickedCol ->
                val currentState = gridPattern[clickedRow][clickedCol]

                val nextState = when (currentState) {
                    DotState.UNKNOWN -> DotState.YES
                    DotState.YES -> DotState.NO
                    DotState.NO -> DotState.UNKNOWN
                }

                val newPattern = Array(7) { row ->
                    Array(5) { col ->
                        if (row == clickedRow && col == clickedCol) nextState else gridPattern[row][col]
                    }
                }

                gridPattern = newPattern
            }
        )

        Spacer(modifier = Modifier.height(32.dp))
        Keyboard(currentPattern = gridPattern)
    }
}

@Composable
fun KeyboardKey(char: Char, isMatch: Boolean){
    val letterData = com.test.pixlettershelper.data.LetterRepository.alphabet.find{ it.char == char}

    val alphaValue = if (isMatch) 1.0f else 0.3f
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(4.dp)
            .alpha(alphaValue)
    ) {
        if (letterData != null){
            Column {
                for(row in 0 until 7){
                    Row{
                        for (col in 0 until 5){
                            val state =letterData.pattern[row][col]
                            val color = if (state == DotState.YES) Color.Green else Color.DarkGray
                            Box(
                                modifier = Modifier
                                    .size(4.dp)
                                    .padding(0.5.dp)
                                    .background(color)
                            )
                        }
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = char.toString(),
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )
    }
}

@Composable
fun Keyboard(currentPattern: Array<Array<DotState>>){
    val rows = listOf("QWERTYUIOP", "ASDFGHJKL", "ZXCVBNM")

    Column(horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(top = 16.dp)
    ) {
        for(rowChars in rows){
            Row(horizontalArrangement = Arrangement.Center) {
                for (char in rowChars){
                    val letterData = com.test.pixlettershelper.data.LetterRepository.alphabet.find { it.char == char }

                    val isMatch = if (letterData != null) doesLetterMatch(letterData,currentPattern)else false

                    KeyboardKey(char= char, isMatch = isMatch)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PixLettersAppPreview() {
    PixelLettersApp()
}