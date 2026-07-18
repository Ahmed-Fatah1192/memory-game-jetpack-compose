package com.tonja.memorygame

class MemoryGame(private val boardSize: BoardSize) {

    val cards: List<MemoryCard>
    var numPairsFound = 0
        private set
    var numCardFlips = 0
        private set

    private var indexOfSingleSelectedCard: Int? = null

    init {
        val chosenIds = (0 until boardSize.pairs).toList()
        val randomizedIds = (chosenIds + chosenIds).shuffled()
        cards = randomizedIds.map { MemoryCard(it) }
    }

    // Returns true if this flip caused a match
    fun flipCard(cardList: MutableList<MemoryCard>, position: Int): Boolean {
        numCardFlips++

        if (indexOfSingleSelectedCard == null) {
            restoreCards(cardList)
            indexOfSingleSelectedCard = position
        } else {
            val foundMatch = checkForMatch(cardList, indexOfSingleSelectedCard!!, position)
            if (foundMatch) numPairsFound++
            indexOfSingleSelectedCard = null
        }

        cardList[position] = cardList[position].copy(isFaceUp = true)
        return indexOfSingleSelectedCard == null && numPairsFound > 0
    }

    private fun checkForMatch(cardList: MutableList<MemoryCard>, position1: Int, position2: Int): Boolean {
        if (cardList[position1].identifier != cardList[position2].identifier) {
            // Not a match: flip both back down after a short delay (handled in UI layer)
            return false
        }
        cardList[position1] = cardList[position1].copy(isMatched = true)
        cardList[position2] = cardList[position2].copy(isMatched = true)
        return true
    }

    private fun restoreCards(cardList: MutableList<MemoryCard>) {
        for (i in cardList.indices) {
            if (!cardList[i].isMatched) {
                cardList[i] = cardList[i].copy(isFaceUp = false)
            }
        }
    }

    fun haveWonGame(): Boolean = numPairsFound == boardSize.pairs
}