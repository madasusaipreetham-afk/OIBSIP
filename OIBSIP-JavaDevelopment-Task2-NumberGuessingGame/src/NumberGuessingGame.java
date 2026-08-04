/**
 * Number Guessing Game
 *
 * The system generates a random number between 1 and 100.
 * The player has 7 attempts to guess the correct number.
 *
 * Features:
 * - Random Number Generation
 * - Attempt Counter
 * - Score Tracking
 * - Play Again Option
 *
 * Author: M.SAI PREETHAM
 */
import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    private Scanner scanner;
    private Random random;

    private int roundsPlayed;
    private int roundsWon;

    // Constructor
    public NumberGuessingGame() {
        scanner = new Scanner(System.in);
        random = new Random();

        roundsPlayed = 0;
        roundsWon = 0;
    }

    // Starts the game
    public void startGame() {

        System.out.println("====================================");
        System.out.println("     NUMBER GUESSING GAME");
        System.out.println("====================================");

        boolean playAgain = true;

        while (playAgain) {

            roundsPlayed++;

            boolean won = playRound();

            if (won) {
                roundsWon++;
            }

            displayScore();

            System.out.print("\nDo you want to play again? (Y/N): ");
            String choice = scanner.next();

            if (!choice.equalsIgnoreCase("Y")) {
                playAgain = false;
            }
        }

        System.out.println("\n====================================");
        System.out.println("Thank you for playing!");
        System.out.println("====================================");

        scanner.close();
    }

    // Plays one round
    private boolean playRound() {

        int secretNumber = random.nextInt(100) + 1;
        int maxAttempts = 7;

        System.out.println("\n------------------------------------");
        System.out.println("Round " + roundsPlayed);
        System.out.println("------------------------------------");
        System.out.println("Guess a number between 1 and 100");
        System.out.println("Maximum Attempts : " + maxAttempts);

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {

            System.out.print("\nAttempt " + attempt + ": ");

            while (!scanner.hasNextInt()) {
                System.out.print("Please enter a valid number: ");
                scanner.next();
            }

            int guess = scanner.nextInt();

            if (guess == secretNumber) {

                System.out.println("\nCongratulations!");
                System.out.println("You guessed the correct number.");
                System.out.println("Attempts Used : " + attempt);

                return true;
            }

            else if (guess < secretNumber) {

                System.out.println("Too Low!");

            }

            else {

                System.out.println("Too High!");

            }

        }

        System.out.println("\nYou have used all attempts.");
        System.out.println("Correct Number : " + secretNumber);

        return false;
    }

    // Displays score
    private void displayScore() {

        System.out.println("\n============== SCORE ==============");

        System.out.println("Rounds Played : " + roundsPlayed);
        System.out.println("Rounds Won    : " + roundsWon);
        System.out.println("Rounds Lost   : " + (roundsPlayed - roundsWon));

        System.out.println("==================================");
    }
}