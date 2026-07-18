package com.tonja.memorygame

data class MemoryCard(
    val identifier: Int,       // which icon/pair this card belongs to
    val isFaceUp: Boolean = false,
    val isMatched: Boolean = false
)
