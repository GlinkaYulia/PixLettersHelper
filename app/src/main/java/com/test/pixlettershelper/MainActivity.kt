package com.test.pixlettershelper

import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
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

        val bigGrid = findViewById<GridLayout>(R.id.pixelGrid)
        val wordInput = findViewById<EditText>(R.id.word_input)
        val wordLettersLayout = findViewById<LinearLayout>(R.id.word_letters_layout)

        wordInput.addTextChangedListener(object : TextWatcher{
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(s: Editable?) {
                wordLettersLayout.removeAllViews()

                val text = s.toString()?.uppercase() ?: ""

                for(char in text){
                    val textView = TextView(this@MainActivity).apply {
                        this.text = char.toString()
                        textSize = 24f
                        setTextColor(Color.WHITE)
                        setPadding(30,20,30,20)
                        setBackgroundColor(Color.DKGRAY)

                        val params = LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.WRAP_CONTENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                        )
                        params.setMargins(8,0,8,0)
                        layoutParams = params

                        setOnClickListener {
                            val letterData = LetterRepository.alphabet.find { it.char == char }

                            if (letterData != null){
                                drawLetterToGrid(bigGrid, letterData,40)
                                setupPixelClicks(bigGrid)
                            }
                        }
                    }
                    wordLettersLayout.addView(textView)
                }
            }
        })

        fillRow(row1, "QWERTYUIOP", bigGrid)
        fillRow(row2, "ASDFGHJKL", bigGrid)
        fillRow(row3, "ZXCVBNM", bigGrid)

        addBackspaceButton(row3)
    }

    private fun fillRow(linearLayout: LinearLayout, keys: String, mainGrid: GridLayout){
        for (char in keys){
            val letterData = LetterRepository.alphabet.find {it.char == char }

            if (letterData != null){
                val keyView = layoutInflater.inflate(R.layout.item_keyboard_letter, linearLayout, false)

                val textView = keyView.findViewById<TextView>(R.id.letterText)
                textView.text = char.toString()

                val grid = keyView.findViewById<GridLayout>(R.id.small_grid)
                drawLetterToGrid(grid,letterData, 10)

                keyView.setOnClickListener {
                    drawLetterToGrid(mainGrid, letterData,40)

                    setupPixelClicks(mainGrid)

                }

                linearLayout.addView(keyView)
            }
        }
    }

    private fun addBackspaceButton(linearLayout: LinearLayout) {
        val backspaceView = android.widget.ImageButton(this).apply {
            setImageResource(android.R.drawable.ic_input_delete)
            setBackgroundColor(Color.TRANSPARENT)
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
                    tag = if (state == DotState.YES) DotState.YES else DotState.UNKNOWN
                }
                gridLayout.addView(pixelView)
            }
        }
    }

    private fun setupPixelClicks(gridLayout: GridLayout){
        for (i in 0 until gridLayout.childCount){
            val pixelView = gridLayout.getChildAt(i)

            pixelView.setOnClickListener { view ->
                val background = view.background

                val currentState = view.tag as? DotState ?: DotState.UNKNOWN

                val nextState = when(currentState) {
                    DotState.UNKNOWN -> DotState.YES
                    DotState.YES -> DotState.NO
                    DotState.NO -> DotState.UNKNOWN
                }

                view.setBackgroundColor(when(nextState) {
                    DotState.YES -> Color.GREEN
                    DotState.NO -> Color.RED
                    DotState.UNKNOWN -> Color.LTGRAY
                })

                view.tag = nextState
            }
        }
    }

}

