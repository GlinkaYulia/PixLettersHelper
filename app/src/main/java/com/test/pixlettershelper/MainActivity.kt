package com.test.pixlettershelper



import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.GridLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

import androidx.compose.ui.unit.dp

import com.test.pixlettershelper.data.LetterRepository
import com.test.pixlettershelper.model.DotState
import com.test.pixlettershelper.model.PixelLetter


class MainActivity : AppCompatActivity() {

    private var activePattern: Array<Array<DotState>>? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            PixelLettersApp()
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
        val gridPattern by remember {
            mutableStateOf(Array(7) { Array(5) { DotState.UNKNOWN } })
        }
        PixelGrid(
            pattern = gridPattern,
            onPixelClick = { clickedRow, clickedCol ->
                val currentState = gridPattern[clickedRow][clickedCol]

                val nextSate = when (currentState) {
                    DotState.UNKNOWN -> DotState.YES
                    DotState.YES -> DotState.NO
                    DotState.NO -> DotState.UNKNOWN
                }

                val newPattern = Array(7) { row ->
                    Array(5) { col ->
                        if (row == clickedRow && col == clickedCol) nextSate else gridPattern[row][col]
                    }
                }
            }
        )
    }

    @Preview(showBackground = true)
    @Composable
    fun PixLettersAppPreview() {
        PixelLettersApp()
    }

