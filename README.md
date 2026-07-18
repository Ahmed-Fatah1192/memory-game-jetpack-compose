# Memory Game (Kotlin + Jetpack Compose)

A memory-matching card game for Android, built with Kotlin and Jetpack Compose. Players flip cards to find matching pairs across three difficulty levels, with move tracking, a live timer, and a saved best time per difficulty.

## Features

- **Three difficulty levels** (Easy, Medium, Hard) with different grid sizes and pair counts
- **Custom card images** — 12 unique images used across difficulties
- **Move counter** — tracks total flips per game
- **Live timer** — counts elapsed time during play
- **Best time persistence** — saves your fastest clear time per difficulty locally on the device (via `SharedPreferences`), so it's remembered even after closing the app
- Standard memory-game matching rules: flip two cards, if they match they stay face-up, if not they flip back down on your next move

## Tech Stack

- **Kotlin**
- **Jetpack Compose** (declarative UI, state management with `remember`/`mutableStateOf`)
- **Coroutines** (`LaunchedEffect` for the timer)
- **SharedPreferences** for local data persistence
- No backend/Firebase — fully self-contained, offline app

## What I practiced building this

- Structuring app logic (`MemoryGame`, `MemoryCard`) completely separately from the UI layer, so the game rules can be reasoned about (and tested) independently of Compose
- Compose's state model — how `mutableStateOf` and recomposition work, including a real debugging case around list mutation vs. reassignment and Compose's structural equality check
- Coroutines for time-based UI updates without blocking the main thread
- Basic local data persistence with `SharedPreferences`

## Getting Started

Clone the repo and open it in Android Studio (Giraffe or newer recommended):

```bash
git clone https://github.com/Ahmed-Fatah1192/memory-game-compose.git
```

Run it on an emulator or physical device via the Run button.

## Screenshots

*(add a gameplay screenshot or short gif here)*
