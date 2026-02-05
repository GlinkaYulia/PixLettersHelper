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
        val size = 20
        val letterA = LetterRepository.alphabet[0]

        drawLetterToGrid(grid,letterA, size)
    }
}

fun drawLetterToGrid(gridLayout: GridLayout, letter: PixelLetter, pixelSize: Int){
    gridLayout.removeAllViews()

    for(row in 0 until 7){
        for (col in 0 until 5){
            val state = letter.pattern[row][col]

            //square view
            val pixelView = View(gridLayout.context).apply {
                layoutParams = GridLayout.LayoutParams().apply {
                    width = pixelSize
                    height = pixelSize
                    setMargins(1,1,1,1)
                }

                //set color
                setBackgroundColor(when(state){
                    DotState.YES -> Color.GREEN
                    DotState.NO -> Color.LTGRAY
                    DotState.UNKNOWN -> Color.WHITE
                })
            }
            gridLayout.addView(pixelView)
        }
    }
}