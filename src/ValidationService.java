public class ValidationService {

    private final int MIN = 1;
    private final int MAX = 100;

    public int validateGuessInput(String input) throws InvalidInputException {

        int guess;

        try {
            guess = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new InvalidInputException("❌ Invalid input! Please enter numbers only.");
        }

        if (guess < MIN || guess > MAX) {
            throw new InvalidInputException("❌ Out of range! Enter a number between " + MIN + " and " + MAX + ".");
        }

        return guess;
    }
}
