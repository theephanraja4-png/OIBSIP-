import javax.swing.JOptionPane;
import java.util.Random;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Random random = new Random();

        int totalScore = 0;
        int rounds = 3;
        int maxAttempts = 5;

        for (int r = 1; r <= rounds; r++) {

            int number = random.nextInt(100) + 1;
            int attempts = 0;
            boolean guessed = false;

            JOptionPane.showMessageDialog(null,
                    "Round " + r + "\nGuess a number between 1 and 100");

            while (attempts < maxAttempts) {

                String input = JOptionPane.showInputDialog(
                        "Attempt " + (attempts + 1) + "/" + maxAttempts +
                        "\nEnter your guess:");

                int guess = Integer.parseInt(input);
                attempts++;

                if (guess == number) {

                    guessed = true;

                    int score = (maxAttempts - attempts + 1) * 10;
                    totalScore += score;

                    JOptionPane.showMessageDialog(null,
                            "Correct! You guessed the number in "
                            + attempts + " attempts.\nScore: " + score);

                    break;

                } 
                else if (guess < number) {

                    JOptionPane.showMessageDialog(null,
                            "Too Low! Try a higher number.");

                } 
                else {

                    JOptionPane.showMessageDialog(null,
                            "Too High! Try a lower number.");
                }
            }

            if (!guessed) {

                JOptionPane.showMessageDialog(null,
                        "You ran out of attempts.\nThe correct number was: "
                        + number);
            }
        }

        JOptionPane.showMessageDialog(null,
                "Game Over\nTotal Score: " + totalScore);
    }
}