package com.tonja.memorygame

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.core.content.edit
import com.tonja.memorygame.ui.theme.MemoryGameTheme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MemoryGameTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    MemoryGameScreen()
                }
            }
        }
    }
}

@Composable
fun MemoryGameScreen() {
    var boardSize by remember { mutableStateOf(BoardSize.EASY) }
    var memoryGame by remember { mutableStateOf(MemoryGame(boardSize)) }
    var cards by remember { mutableStateOf(memoryGame.cards.toMutableList()) }
    var secondsElapsed by remember { mutableIntStateOf(0) }
    var isRunning by remember { mutableStateOf(true) }

    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("memory_game", Context.MODE_PRIVATE) }
    var bestTime by remember {
        mutableStateOf(prefs.getInt("best_${boardSize.name}", Int.MAX_VALUE))
    }

    LaunchedEffect(isRunning, boardSize) {
        while (isRunning) {
            delay(1000L)
            secondsElapsed++
        }
    }

    fun startNewGame(newSize: BoardSize) {
        boardSize = newSize
        memoryGame = MemoryGame(newSize)
        cards = memoryGame.cards.toMutableList()
        secondsElapsed = 0
        isRunning = true
        bestTime = prefs.getInt("best_${newSize.name}", Int.MAX_VALUE)
    }

    Column(modifier = Modifier.fillMaxSize().padding(8.dp)) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Text("Moves: ${memoryGame.numCardFlips}")
            Spacer(Modifier.weight(1f))
            Text("Time: ${secondsElapsed}s")
            Spacer(Modifier.weight(1f))
            Text("Best: ${if (bestTime == Int.MAX_VALUE) "--" else "${bestTime}s"}")
        }

        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
            Button(onClick = { startNewGame(BoardSize.EASY) }) { Text("Easy") }
            Spacer(Modifier.width(8.dp))
            Button(onClick = { startNewGame(BoardSize.MEDIUM) }) { Text("Medium") }
            Spacer(Modifier.width(8.dp))
            Button(onClick = { startNewGame(BoardSize.HARD) }) { Text("Hard") }
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(boardSize.getWidth()),
            modifier = Modifier.weight(1f).padding(8.dp)
        ) {
            itemsIndexed(cards) { index, card ->
                MemoryCardItem(card = card) {
                    if (!card.isFaceUp && !card.isMatched) {
                        val newCards = cards.toMutableList()
                        memoryGame.flipCard(newCards, index)
                        cards = newCards
                        if (memoryGame.haveWonGame()) {
                            isRunning = false
                            if (secondsElapsed < bestTime) {
                                bestTime = secondsElapsed
                                prefs.edit { putInt("best_${boardSize.name}", bestTime) }
                            }
                        }
                    }
                }
            }
        }
    }
}

val cardIcons = listOf(
    R.drawable.photo_1,
    R.drawable.photo_2,
    R.drawable.photo_3,
    R.drawable.photo_4,
    R.drawable.photo_5,
    R.drawable.photo_6,
    R.drawable.photo_7,
    R.drawable.photo_8,
    R.drawable.photo_9,
    R.drawable.photo_10,
    R.drawable.photo_11,
    R.drawable.photo_12
)
@Composable
fun MemoryCardItem(card: MemoryCard, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .padding(4.dp)
            .aspectRatio(1f)
            .clickable(enabled = !card.isMatched) { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = if (card.isFaceUp || card.isMatched)
                MaterialTheme.colorScheme.primaryContainer
            else MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
            if (card.isFaceUp || card.isMatched) {
                Image(
                    painter = painterResource(id = cardIcons[card.identifier]),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize().padding(4.dp)
                )

            }
        }
    }
}