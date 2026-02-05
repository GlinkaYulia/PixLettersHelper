package com.test.pixlettershelper

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.GridLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.test.pixlettershelper.data.LetterRepository
import com.test.pixlettershelper.model.DotState
import com.test.pixlettershelper.model.PixelLetter

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val row1 = findViewById<LinearLayout>(R.id.row1Layout)
        val row2 = findViewById<LinearLayout>(R.id.row2Layout)
        val row3 = findViewById<LinearLayout>(R.id.row3Layout)

        fillRow(row1, "QWERTYUIOP")
        fillRow(row2, "ASDFGHJKL")
        fillRow(row3, "ZXCVBNM")

        addBackspaceButton(row3)
    }

    private fun fillRow(linearLayout: LinearLayout, keys: String){
        for (char in keys){
            val letterData = LetterRepository.alphabet.find {it.char == char }

            if (letterData != null){
                val keyView = layoutInflater.inflate(R.layout.item_keyboard_letter, linearLayout, false)

                val textView = keyView.findViewById<TextView>(R.id.letterText)
                textView.text = char.toString()

                val grid = keyView.findViewById<GridLayout>(R.id.small_grid)
                drawLetterToGrid(grid,letterData, 6)

                keyView.setOnClickListener {

                }

                linearLayout.addView(keyView)
            }
        }
    }

    private fun addBackspaceButton(linearLayout: LinearLayout) {
        val backspaceView = android.widget.ImageButton(this).apply {
            setImageResource(android.R.drawable.ic_input_delete) // Стандартна іконка
            setBackgroundColor(Color.TRANSPARENT) // Прозорий фон
            setPadding(20, 20, 20, 20)

            setOnClickListener {
            }
        }
        linearLayout.addView(backspaceView)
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

}

