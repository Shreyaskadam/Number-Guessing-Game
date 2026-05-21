import java.util.Scanner;

/**
 * Number Guessing Game
 * --------------------
 * The computer picks a random number within a range that depends on the level.
 * You guess until you find it or run out of attempts.
 * Score increases when you win (fewer guesses = more points).
 */
public class NumberGuessingGame {

    // Scanner reads input from the keyboard (System.in)
    private static final Scanner scanner = new Scanner(System.in);

    // Total score carried across all levels in one play session
    private static int totalScore = 0;

    // Current level (starts at 1, increases after each successful round)
    private static int currentLevel = 1;

    // Maximum level — game ends after completing this level
    private static final int MAX_LEVEL = 3;

    public static void main(String[] args) {
        printWelcome();

        // Main game loop: play levels until player quits or beats all levels
        boolean playing = true;
        while (playing && currentLevel <= MAX_LEVEL) {
            playing = playLevel(currentLevel);
        }

        printFinalResults();
        scanner.close();
    }

    /**
     * Runs one level: sets range and attempts, picks secret number, handles guesses.
     *
     * @param level the level number (1, 2, or 3)
     * @return false if the player chose to quit; true otherwise
     */
    private static boolean playLevel(int level) {
        // Each level gets a wider range and slightly fewer relative attempts
        int min = 1;
        int max = getMaxForLevel(level);
        int maxAttempts = getAttemptsForLevel(level);

        // Random number in [min, max] inclusive
        int secretNumber = (int) (Math.random() * (max - min + 1)) + min;

        System.out.println("\n========== LEVEL " + level + " ==========");
        System.out.println("Guess a number between " + min + " and " + max + ".");
        System.out.println("You have " + maxAttempts + " attempts.");
        System.out.println("Type 'q' at any time to quit.\n");

        int attemptsUsed = 0;

        while (attemptsUsed < maxAttempts) {
            System.out.print("Attempt " + (attemptsUsed + 1) + "/" + maxAttempts + " - Your guess: ");

            String input = scanner.nextLine().trim();

            // Allow player to exit mid-level
            if (input.equalsIgnoreCase("q")) {
                System.out.println("You quit the game. Goodbye!");
                return false;
            }

            // Validate that input is a whole number in range
            int guess;
            try {
                guess = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number (or 'q' to quit).");
                continue; // Does not count as an attempt
            }

            if (guess < min || guess > max) {
                System.out.println("Stay between " + min + " and " + max + ".");
                continue; // Invalid range does not count as an attempt
            }

            attemptsUsed++;

            if (guess == secretNumber) {
                int levelScore = calculateScore(level, maxAttempts, attemptsUsed);
                totalScore += levelScore;

                System.out.println("\nCorrect! The number was " + secretNumber + ".");
                System.out.println("Level score: +" + levelScore + " | Total score: " + totalScore);

                currentLevel++;
                if (currentLevel <= MAX_LEVEL) {
                    System.out.println("\nAdvancing to Level " + currentLevel + "...");
                }
                return true;
            } else if (guess < secretNumber) {
                System.out.println("Too low! Try higher.");
            } else {
                System.out.println("Too high! Try lower.");
            }
        }

        // Out of attempts — reveal answer and offer retry or quit
        System.out.println("\nOut of attempts! The number was " + secretNumber + ".");
        System.out.println("No points for this level.");

        return askRetryLevel(level);
    }

    /**
     * Score formula: base points per level × bonus for unused attempts.
     * Higher levels are worth more; guessing in fewer tries adds a multiplier.
     */
    private static int calculateScore(int level, int maxAttempts, int attemptsUsed) {
        int basePoints = level * 100;
        int remainingAttempts = maxAttempts - attemptsUsed;
        // Each leftover attempt adds 10% of base (reward efficiency)
        double bonusMultiplier = 1.0 + (remainingAttempts * 0.1);
        return (int) (basePoints * bonusMultiplier);
    }

    /** Upper bound of the secret number for each level */
    private static int getMaxForLevel(int level) {
        switch (level) {
            case 1:
                return 10;   // Easy: 1-10
            case 2:
                return 50;   // Medium: 1-50
            case 3:
                return 100;  // Hard: 1-100
            default:
                return 100;
        }
    }

    /** How many wrong guesses (valid guesses) are allowed per level */
    private static int getAttemptsForLevel(int level) {
        switch (level) {
            case 1:
                return 5;
            case 2:
                return 7;
            case 3:
                return 10;
            default:
                return 10;
        }
    }

    /** After failing a level, player can retry same level or quit */
    private static boolean askRetryLevel(int level) {
        while (true) {
            System.out.print("Retry Level " + level + "? (y/n): ");
            String choice = scanner.nextLine().trim().toLowerCase();
            if (choice.equals("y") || choice.equals("yes")) {
                return true;
            }
            if (choice.equals("n") || choice.equals("no")) {
                return false;
            }
            System.out.println("Please enter y or n.");
        }
    }

    private static void printWelcome() {
        System.out.println("+--------------------------------------+");
        System.out.println("|     NUMBER GUESSING GAME             |");
        System.out.println("+--------------------------------------+");
        System.out.println("|  * 3 levels - range grows each time  |");
        System.out.println("|  * Score = level x 100 + bonuses     |");
        System.out.println("|  * Fewer guesses = higher score      |");
        System.out.println("|  * Type 'q' anytime to quit          |");
        System.out.println("+--------------------------------------+");
    }

    private static void printFinalResults() {
        System.out.println("\n========== GAME OVER ==========");
        if (currentLevel > MAX_LEVEL) {
            System.out.println("Congratulations! You completed all " + MAX_LEVEL + " levels!");
        } else {
            System.out.println("You stopped at Level " + currentLevel + ".");
        }
        System.out.println("Final total score: " + totalScore);
        System.out.println("Thanks for playing!");
    }
}
