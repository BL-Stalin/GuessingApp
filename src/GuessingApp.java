import java.util.Scanner;

public class GuessingApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Guessing App!");

        boolean playAgain = true;

        while (playAgain) {

            GameConfig gameConfig = new GameConfig();
            gameConfig.showRules();

            System.out.print("Enter your name: ");
            String playerName = scanner.nextLine();

            int targetNumber = gameConfig.getTargetNumber();
            int maxAttempts = gameConfig.getMaxAttempts();
            int maxHints = gameConfig.getMaxHints();

            int attempts = 0;
            int hintCount = 0;
            boolean isWin = false;

            GuessValidator guessValidator = new GuessValidator();
            HintService hintService = new HintService();
            ValidationService validationService = new ValidationService();
            StorageService storageService = new StorageService();

            while (attempts < maxAttempts) {

                System.out.print("Enter your guess: ");
                String input = scanner.nextLine();

                int guess;

                try {
                    guess = validationService.validateGuessInput(input);
                } catch (InvalidInputException e) {
                    System.out.println(e.getMessage());
                    System.out.println("⚠️ This attempt will NOT be counted.\n");
                    continue;
                }

                attempts++;

                String result = guessValidator.validateGuess(guess, targetNumber);

                if (result.equals("CORRECT")) {
                    System.out.println("✅ Correct! You guessed the number in " + attempts + " attempts.");
                    isWin = true;
                    break;
                } else if (result.equals("LOW")) {
                    System.out.println("📈 Higher!");
                } else {
                    System.out.println("📉 Lower!");
                }

                // Hint generation after wrong guess
                if (hintCount < maxHints) {
                    hintCount++;
                    System.out.println(hintService.generateHint(targetNumber, hintCount));
                } else {
                    System.out.println("⚠️ No more hints available.");
                }

                System.out.println("Attempts left: " + (maxAttempts - attempts));
                System.out.println();
            }

            if (!isWin) {
                System.out.println("❌ Game Over! You've used all attempts.");
                System.out.println("The correct number was: " + targetNumber);
            }

            // Save result
            storageService.saveResult(playerName, attempts, isWin);
            System.out.println("💾 Game result saved!");

            // Show previous results
            storageService.showPastResults();

            // Restart or exit
            System.out.print("Do you want to play again? (Y/N): ");
            String choice = scanner.nextLine().trim();

            if (!choice.equalsIgnoreCase("Y")) {
                playAgain = false;
                System.out.println("\n👋 Thanks for playing! Exiting the game...");
            }

            System.out.println();
        }

        scanner.close();
    }
}
