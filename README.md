# Rock Paper Scissors (Java)

A console Rock–Paper–Scissors game against the computer, written in Java with a simple object-oriented structure.

## How it works
1. Enter your name.
2. Pick **Rock**, **Paper** or **Scissors**.
3. The computer picks a random move and the winner is shown along with the score.

## Project structure
| File | Role |
|---|---|
| `Main.java` | Entry point — reads the player's name and choice |
| `Player.java` | Holds the player's name and current choice (encapsulation with getters/setters) |
| `Game.java` | Generates the computer's move, decides the winner and keeps the score |

## Run it
Requires Java 8+.
```bash
cd src
javac *.java
java Main
```

## Ideas for next versions
- Play multiple rounds until the player quits
- Accept input in any letter case (`rock`, `ROCK`, `Rock`)
- Best-of-5 mode with a final winner
