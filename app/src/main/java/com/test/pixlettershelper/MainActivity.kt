package com.test.pixlettershelper

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.GridLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.test.pixlettershelper.data.LetterRepository
import com.test.pixlettershelper.model.DotState
import com.test.pixlettershelper.model.PixelLetter

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val grid = findViewById<GridLayout>(R.id.pixelGrid)

        val letterA = LetterRepository.alphabet[0]

        drawLetterToGrid(grid,letterA)
    }
}

fun drawLetterToGrid(gridLayout: GridLayout, letter: PixelLetter){
    gridLayout.removeAllViews()

    for(row in 0 until 7){
        for (col in 0 until 5){
            val state = letter.pattern[row][col]

            //square view
            val pixelView = View(gridLayout.context).apply {
                layoutParams = GridLayout.LayoutParams().apply {
                    width = 20
                    height = 20
                    setMargins(2,2,2,2)
                }

                //set color
                setBackgroundColor(when(state){
                    DotState.YES -> Color.GREEN
                    DotState.NO -> Color.RED
                    DotState.UNKNOWN -> Color.LTGRAY
                })
            }
            gridLayout.addView(pixelView)
        }
    }
}