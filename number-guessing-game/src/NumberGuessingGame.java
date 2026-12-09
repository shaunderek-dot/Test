import java.util.Random;
import java.util.Scanner;

/**
 * A simple number guessing game.
 * The computer picks a number from 1 to 100, and you try to guess it.
 */
public class NumberGuessingGame {

    private static final int MIN = 1;
    private static final int MAX = 100;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int secret = random.nextInt(MAX - MIN + 1) + MIN;
        int attempts = 0;

        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I'm thinking of a number between " + MIN + " and " + MAX + ".");

        while (true) {
            System.out.print("Your guess: ");

            if (!scanner.hasNextInt()) {
                if (!scanner.hasNext()) {
                    break; // no more input
                }
                System.out.println("Please enter a whole number.");
                scanner.next();
                continue;
            }

            int guess = scanner.nextInt();
            attempts++;

            if (guess < MIN || guess > MAX) {
                System.out.println("Out of range. Pick a number from " + MIN + " to " + MAX + ".");
            } else if (guess < secret) {
                System.out.println("Too low!");
            } else if (guess > secret) {
                System.out.println("Too high!");
            } else {
                System.out.println("Correct! You got it in " + attempts + " tries.");
                break;
            }
        }

        scanner.close();
    }
}
