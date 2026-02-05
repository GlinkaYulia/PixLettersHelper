package com.test.pixlettershelper.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.GridLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.test.pixlettershelper.R
import com.test.pixlettershelper.drawLetterToGrid
import com.test.pixlettershelper.model.PixelLetter

class KeyboardAdapter(private val letters: List<PixelLetter>) : RecyclerView.Adapter<KeyboardAdapter.LetterViewHolder>() {

    class LetterViewHolder(view: View) : RecyclerView.ViewHolder(view){
        val grid: GridLayout = view.findViewById(R.id.small_grid)
        val text: TextView = view.findViewById(R.id.letterText)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LetterViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_keyboard_letter, parent, false)
        return LetterViewHolder(view)
    }

    override fun onBindViewHolder(holder: LetterViewHolder, position: Int) {
        val letter = letters[position]

        drawLetterToGrid(holder.grid, letter, 8)
    }

    override fun getItemCount() = letters.size

}