# Number Guessing Game

A simple Java console game. The computer picks a number from 1 to 100, and you guess it. After each guess it tells you whether you're too high or too low.

## Requirements

- Java 11 or newer ([download](https://adoptium.net/))

## How to run

From the project folder:

```bash
javac -d out src/NumberGuessingGame.java
java -cp out NumberGuessingGame
```

## Example

```
Welcome to the Number Guessing Game!
I'm thinking of a number between 1 and 100.
Your guess: 50
Too high!
Your guess: 25
Too low!
Your guess: 37
Correct! You got it in 3 tries.
```

## Ideas to extend it

- Add difficulty levels with different ranges
- Limit the number of guesses
- Ask to play again after winning
