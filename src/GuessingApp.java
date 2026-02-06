import java.util.Scanner;

public class GuessingApp {

    public static void main(String[] args) {

        System.out.println("Welcome to the Guessing App!");

        GameConfig gameConfig = new GameConfig();
        gameConfig.showRules();

        Scanner scanner = new Scanner(System.in);

        int targetNumber = gameConfig.getTargetNumber();
        int maxAttempts = gameConfig.getMaxAttempts();
        int maxHints = gameConfig.getMaxHints();

        int attempts = 0;
        int hintCount = 0;

        GuessValidator guessValidator = new GuessValidator();
        HintService hintService = new HintService();
        ValidationService validationService = new ValidationService();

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

        if (attempts == maxAttempts) {
            System.out.println("❌ Game Over! You've used all attempts.");
            System.out.println("The correct number was: " + targetNumber);
        }

        scanner.close();
    }
}
