public class HintService {

    public String generateHint(int targetNumber, int hintCount) {

        if (hintCount == 1) {
            if (targetNumber % 2 == 0) {
                return "Hint: The number is EVEN.";
            } else {
                return "Hint: The number is ODD.";
            }
        }

        if (hintCount == 2) {
            if (targetNumber <= 50) {
                return "Hint: The number is between 1 and 50.";
            } else {
                return "Hint: The number is between 51 and 100.";
            }
        }

        if (hintCount == 3) {
            if (targetNumber % 3 == 0) {
                return "Hint: The number is divisible by 3.";
            } else if (targetNumber % 5 == 0) {
                return "Hint: The number is divisible by 5.";
            } else {
                return "Hint: The number is NOT divisible by 3 or 5.";
            }
        }

        return "No more hints available.";
    }
}
