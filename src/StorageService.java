import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class StorageService {

    private final String FILE_NAME = "game_results.txt";

    public void saveResult(String playerName, int attempts, boolean isWin) {

        String result = isWin ? "WIN" : "LOSE";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {

            writer.write("Player: " + playerName + ", Attempts: " + attempts + ", Result: " + result);
            writer.newLine();

        } catch (IOException e) {
            System.out.println("❌ Error saving game result: " + e.getMessage());
        }
    }

    public void showPastResults() {

        System.out.println("\n📜 Previous Game Results:");

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;
            boolean hasData = false;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                hasData = true;
            }

            if (!hasData) {
                System.out.println("No previous records found.");
            }

        } catch (IOException e) {
            System.out.println("No previous records found.");
        }

        System.out.println();
    }
}
