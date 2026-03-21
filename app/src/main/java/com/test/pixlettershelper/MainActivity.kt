package com.test.pixlettershelper

import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Button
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
import org.w3c.dom.Text

class MainActivity : AppCompatActivity() {

    private var activePattern: Array<Array<DotState>>? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val row1 = findViewById<LinearLayout>(R.id.row1Layout)
        val row2 = findViewById<LinearLayout>(R.id.row2Layout)
        val row3 = findViewById<LinearLayout>(R.id.row3Layout)

        val applyButton = findViewById<Button>(R.id.apply_button)
        val bigGrid = findViewById<GridLayout>(R.id.pixelGrid)
        val wordInput = findViewById<EditText>(R.id.word_input)
        val wordLettersLayout = findViewById<LinearLayout>(R.id.word_letters_layout)

        val currentWordPattern = mutableListOf<Array<Array<DotState>>>()

        wordInput.addTextChangedListener(object : TextWatcher{
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(s: Editable?) {
                wordLettersLayout.removeAllViews()
                currentWordPattern.clear()

                val text = s.toString()?.uppercase() ?: ""

                for(char in text){
                    val letterData = LetterRepository.alphabet.find { it.char == char }

                    if (letterData != null){
                        val workingPattern = Array(7){ row ->
                            Array(5){ col ->
                                val originalState = letterData.pattern[row][col]
                                if(originalState == DotState.YES){
                                    DotState.YES
                                } else{
                                    DotState.UNKNOWN
                                }
                            }
                        }
                        currentWordPattern.add(workingPattern)

                    val wordItemView = layoutInflater.inflate(R.layout.item_word_letter, wordLettersLayout, false)

                    val textView = wordItemView.findViewById<TextView>(R.id.word_letter_text)
                    textView.text = char.toString()

                    val smallGrid = wordItemView.findViewById<GridLayout>(R.id.word_small_grid)

                    drawPatternToGrid(smallGrid, workingPattern, 10)

                    wordItemView.setOnClickListener {
                        drawPatternToGrid(bigGrid, workingPattern, 40)
                        setupPixelClicks(bigGrid, workingPattern, smallGrid)
                        activePattern = workingPattern
                        findViewById<Button>(R.id.apply_button).performClick()
                    }
                    wordLettersLayout.addView(wordItemView)
                    }
                }
            }
        })

        fillRow(row1, "QWERTYUIOP", bigGrid)
        fillRow(row2, "ASDFGHJKL", bigGrid)
        fillRow(row3, "ZXCVBNM", bigGrid)

        applyButton.setOnClickListener {
            val patternToCheck = activePattern ?: currentWordPattern.firstOrNull()
            if (patternToCheck == null) return@setOnClickListener
            val rows = listOf(row1, row2, row3)
            for(rowLayout in rows){
                for (i in 0 until rowLayout.childCount){
                    val keyView = rowLayout.getChildAt(i)
                    val textView = keyView.findViewById<TextView>(R.id.letterText)

                    val char = textView.text.toString().firstOrNull() ?: continue
                    val letterData = LetterRepository.alphabet.find { it.char == char }

                    if (letterData != null){
                        val isMatch = doesLetterMatch(letterData, patternToCheck)

                        if (isMatch){
                            keyView.alpha = 1.0f
                        } else{
                            keyView.alpha = 0.3f
                        }
                    }
                }
            }
        }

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

                linearLayout.addView(keyView)
            }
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
                    tag = if (state == DotState.YES) DotState.YES else DotState.UNKNOWN
                }
                gridLayout.addView(pixelView)
            }
        }
    }

    fun drawPatternToGrid(gridLayout: GridLayout, pattern: Array<Array<DotState>>, pixelSize: Int){
        gridLayout.removeAllViews()

        for(row in 0 until 7) {
            for (col in 0 until 5) {
                val state = pattern[row][col]

                val pixelView = View(gridLayout.context).apply {
                    layoutParams = GridLayout.LayoutParams().apply {
                        width = pixelSize
                        height = pixelSize
                        setMargins(1, 1, 1, 1)
                    }

                    setBackgroundColor(
                        when (state) {
                            DotState.YES -> Color.GREEN
                            DotState.NO -> Color.RED
                            DotState.UNKNOWN -> Color.LTGRAY
                        }
                    )
                    tag = Pair(row,col)
                }
                gridLayout.addView(pixelView)
            }
        }
    }

    private fun setupPixelClicks(gridLayout: GridLayout, workingPattern: Array<Array<DotState>>,smallGrid: GridLayout){
        for (i in 0 until gridLayout.childCount){
            val pixelView = gridLayout.getChildAt(i)

            pixelView.setOnClickListener { view ->

                val (row,col) = view.tag as Pair<Int, Int>

                val currentState = workingPattern[row][col]

                val nextState = when(currentState) {
                    DotState.UNKNOWN -> DotState.YES
                    DotState.YES -> DotState.NO
                    DotState.NO -> DotState.UNKNOWN
                }

                workingPattern[row][col] = nextState

                view.setBackgroundColor(when(nextState) {
                    DotState.YES -> Color.GREEN
                    DotState.NO -> Color.RED
                    DotState.UNKNOWN -> Color.LTGRAY
                })
                val applyBtn = gridLayout.rootView.findViewById<Button>(R.id.apply_button)
                applyBtn.performClick()
                drawPatternToGrid(smallGrid, workingPattern,10)
            }
        }
    }

    private fun doesLetterMatch(letter: PixelLetter, globalPattern: Array<Array<DotState>>): Boolean{
        for(row in 0 until 7) {
            for (col in 0 until 5) {
                val globalState = globalPattern[row][col]
                val letterState = letter.pattern[row][col]

                if (globalState == DotState.YES && letterState != DotState.YES){
                    return false
                }

                if (globalState == DotState.NO && letterState != DotState.NO){
                    return false
                }
            }
        }
        return true

    }

}

