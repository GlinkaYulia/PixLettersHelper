package com.test.pixlettershelper.model

data class PixelLetter(
    val char: Char,
    val pattern: List<List<DotState>> //5*7
)
