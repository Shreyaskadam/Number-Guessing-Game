# Number Guessing Game

A console-based Java game with **3 levels**, **scoring**, and hints (too high / too low).

## How to run

```bash
cd "Guessing Number Game"
javac NumberGuessingGame.java
java NumberGuessingGame
```

Requires Java 8 or newer.

## Rules

| Level | Range   | Max attempts |
|-------|---------|--------------|
| 1     | 1–10    | 5            |
| 2     | 1–50    | 7            |
| 3     | 1–100   | 10           |

- **Score**: `level × 100`, plus a bonus for each attempt you did not use.
- Invalid input or out-of-range guesses do not count as attempts.
- Type `q` to quit anytime.
- If you fail a level, you can retry it or exit.

## Project structure

```
Guessing Number Game/
├── NumberGuessingGame.java   # Main game (single file)
└── README.md
```
