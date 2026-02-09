package com.test.pixlettershelper.data

import com.test.pixlettershelper.model.DotState
import com.test.pixlettershelper.model.PixelLetter

object LetterRepository {

    private fun row(vararg ints: Int): List<DotState>{
        return ints.map { if (it == 1) DotState.YES else DotState.NO }
    }

    val alphabet = listOf(

        PixelLetter('A', listOf(
            row(0,1,1,1,0),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,1,1,1,1),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,0,0,0,1)
        )),

        PixelLetter('B', listOf(
            row(1,1,1,1,0),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,1,1,1,0),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,1,1,1,0)
        )),

        PixelLetter('C', listOf(
            row(0,1,1,1,0),
            row(1,0,0,0,1),
            row(1,0,0,0,0),
            row(1,0,0,0,0),
            row(1,0,0,0,0),
            row(1,0,0,0,1),
            row(0,1,1,1,0)
        )),

        PixelLetter('D', listOf(
            row(1,1,1,1,0),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,1,1,1,0)
        )),

        PixelLetter('E', listOf(
            row(1,1,1,1,1),
            row(1,0,0,0,0),
            row(1,0,0,0,0),
            row(1,1,1,1,0),
            row(1,0,0,0,0),
            row(1,0,0,0,0),
            row(1,1,1,1,1)
        )),

        PixelLetter('F', listOf(
            row(1,1,1,1,1),
            row(1,0,0,0,0),
            row(1,0,0,0,0),
            row(1,1,1,1,0),
            row(1,0,0,0,0),
            row(1,0,0,0,0),
            row(1,0,0,0,0)
        )),

        PixelLetter('G', listOf(
            row(0,1,1,1,0),
            row(1,0,0,0,1),
            row(1,0,0,0,0),
            row(1,0,0,1,1),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(0,1,1,1,0)
        )),

        PixelLetter('H', listOf(
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,1,1,1,1),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,0,0,0,1)
        )),

        PixelLetter('I', listOf(
            row(1,1,1,1,1),
            row(0,0,1,0,0),
            row(0,0,1,0,0),
            row(0,0,1,0,0),
            row(0,0,1,0,0),
            row(0,0,1,0,0),
            row(1,1,1,1,1)
        )),

        PixelLetter('J', listOf(
            row(1,1,1,1,1),
            row(0,0,0,1,0),
            row(0,0,0,1,0),
            row(0,0,0,1,0),
            row(0,0,0,1,0),
            row(1,0,0,1,0),
            row(0,1,1,0,0)
        )),

        PixelLetter('K', listOf(
            row(1,0,0,0,1),
            row(1,0,0,1,0),
            row(1,0,1,0,0),
            row(1,1,0,0,0),
            row(1,0,1,0,0),
            row(1,0,0,1,0),
            row(1,0,0,0,1)
        )),

        PixelLetter('L', listOf(
            row(1,0,0,0,0),
            row(1,0,0,0,0),
            row(1,0,0,0,0),
            row(1,0,0,0,0),
            row(1,0,0,0,0),
            row(1,0,0,0,0),
            row(1,1,1,1,1)
        )),

        PixelLetter('M', listOf(
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,1,0,1,1),
            row(1,0,1,0,1),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,0,0,0,1)
        )),

        PixelLetter('N', listOf(
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,1,0,0,1),
            row(1,0,1,0,1),
            row(1,0,0,1,1),
            row(1,0,0,0,1),
            row(1,0,0,0,1)
        )),

        PixelLetter('O', listOf(
            row(0,1,1,1,0),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(0,1,1,1,0)
        )),

        PixelLetter('P', listOf(
            row(1,1,1,1,0),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,1,1,1,0),
            row(1,0,0,0,0),
            row(1,0,0,0,0),
            row(1,0,0,0,0)
        )),

        PixelLetter('Q', listOf(
            row(0,1,1,1,0),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,0,1,0,1),
            row(1,0,0,1,0),
            row(0,1,1,0,1)
        )),

        PixelLetter('R', listOf(
            row(1,1,1,1,0),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,1,1,1,0),
            row(1,0,1,0,0),
            row(1,0,0,1,0),
            row(1,0,0,0,1)
        )),

        PixelLetter('S', listOf(
            row(0,1,1,1,1),
            row(1,0,0,0,1),
            row(1,0,0,0,0),
            row(0,1,1,1,0),
            row(0,0,0,0,1),
            row(1,0,0,0,1),
            row(0,1,1,1,0)
        )),

        PixelLetter('T', listOf(
            row(1,1,1,1,1),
            row(0,0,1,0,0),
            row(0,0,1,0,0),
            row(0,0,1,0,0),
            row(0,0,1,0,0),
            row(0,0,1,0,0),
            row(0,0,1,0,0)
        )),

        PixelLetter('U', listOf(
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(0,1,1,1,0)
        )),

        PixelLetter('V', listOf(
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(0,1,0,1,0),
            row(0,0,1,0,0)
        )),

        PixelLetter('W', listOf(
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(1,0,1,0,1),
            row(1,0,1,0,1),
            row(0,1,0,1,0)
        )),

        PixelLetter('X', listOf(
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(0,1,0,1,0),
            row(0,0,1,0,0),
            row(0,1,0,1,0),
            row(1,0,0,0,1),
            row(1,0,0,0,1)
        )),

        PixelLetter('Y', listOf(
            row(1,0,0,0,1),
            row(1,0,0,0,1),
            row(0,1,0,1,0),
            row(0,0,1,0,0),
            row(0,0,1,0,0),
            row(0,0,1,0,0),
            row(0,0,1,0,0)
        )),

        PixelLetter('Z', listOf(
            row(1,1,1,1,1),
            row(0,0,0,0,1),
            row(0,0,0,1,0),
            row(0,0,1,0,0),
            row(0,1,0,0,0),
            row(1,0,0,0,0),
            row(1,1,1,1,1)
        ))

    )
}