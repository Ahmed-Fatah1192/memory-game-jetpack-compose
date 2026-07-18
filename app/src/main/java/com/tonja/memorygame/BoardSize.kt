package com.tonja.memorygame

enum class BoardSize(val pairs: Int) {
    EASY(4),
    MEDIUM(9),
    HARD(12);

    fun getNumCards(): Int = pairs * 2

    fun getWidth(): Int = when (this) {
        EASY -> 2
        MEDIUM -> 3
        HARD -> 4
    }
}