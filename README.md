# Rock Paper Scissors (Java)

A console Rock–Paper–Scissors game against the computer, written in Java with a simple object-oriented structure.

## How it works
1. Enter your name.
2. Play a **3-round match**: each round, pick **Rock**, **Paper** or **Scissors** (any letter case works, e.g. `paper` or `ROCK`).
3. The computer picks a random move every round and the running score is shown.
4. Invalid input doesn't waste a round: you're asked again.
5. After 3 rounds the final result and the match winner are shown, and you can choose to play again (`yes`/`no`).

## Project structure
| File | Role |
|---|---|
| `Main.java` | Entry point — runs the 3-round match loop, shows the final winner and handles play-again |
| `Player.java` | Holds the player's name and current choice (encapsulation with getters/setters) |
| `Game.java` | Validates input, generates the computer's move, decides each round's winner and keeps the score |

## Run it
Requires Java 8+.
```bash
cd src
javac *.java
java Main
```

## Ideas for next versions
- Let the player choose the number of rounds (3, 5 or 7)
- Shortcut inputs (`r`, `p`, `s`)
