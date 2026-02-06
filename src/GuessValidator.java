public class GuessValidator {

    public String validateGuess(int guess, int target) {

        if (guess == target) {
            return "CORRECT";
        } else if (guess < target) {
            return "LOW";
        } else {
            return "HIGH";
        }
    }
}
