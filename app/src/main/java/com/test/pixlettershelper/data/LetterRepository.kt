package com.test.pixlettershelper.data

import com.test.pixlettershelper.model.DotState
import com.test.pixlettershelper.model.PixelLetter

object LetterRepository {

    private fun row(vararg ints: Int): List<DotState>{
        return ints.map { if (it == 1) DotState.YES else DotState.NO }
    }

    val alphabet = listOf(
        PixelLetter(
            char = 'A',
            pattern = listOf(
                row(0, 1, 1, 1, 0),
                row(1, 0, 0, 0, 1),
                row(1, 0, 0, 0, 1),
                row(1, 1, 1, 1, 1),
                row(1, 0, 0, 0, 1),
                row(1, 0, 0, 0, 1),
                row(1, 0, 0, 0, 1)
            )
        ),
        PixelLetter(
            char = 'B',
            pattern = listOf(
                row(1, 1, 1, 1, 0),
                row(1, 0, 0, 0, 1),
                row(1, 0, 0, 0, 1),
                row(1, 1, 1, 1, 1),
                row(1, 0, 0, 0, 1),
                row(1, 0, 0, 0, 1),
                row(1, 1, 1, 1, 0))
        )
    )
}