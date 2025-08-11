import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class GuessTheNumberGUI extends JFrame {
    private int numberToGuess;
    private int attemptsLeft;
    private int maxAttempts = 5;
    private int roundsWon = 0;
    private int totalRounds = 0;

    private JTextField guessField;
    private JButton guessButton, newGameButton;
    private JLabel messageLabel, scoreLabel;

    public GuessTheNumberGUI() {
        setTitle("Number Guessing Game 🎯");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        messageLabel = new JLabel("Guess a number between 1 and 100");
        messageLabel.setPreferredSize(new Dimension(350, 30));

        guessField = new JTextField(10);
        guessButton = new JButton("Guess");
        newGameButton = new JButton("New Round");

        scoreLabel = new JLabel("Score: 0 wins out of 0 rounds");
        scoreLabel.setPreferredSize(new Dimension(350, 30));

        add(messageLabel);
        add(guessField);
        add(guessButton);
        add(newGameButton);
        add(scoreLabel);

        startNewRound();

        // Guess button action
        guessButton.addActionListener(e -> checkGuess());

        // New game button action
        newGameButton.addActionListener(e -> startNewRound());
    }

    private void startNewRound() {
        Random random = new Random();
        numberToGuess = random.nextInt(100) + 1;
        attemptsLeft = maxAttempts;
        totalRounds++;
        messageLabel.setText("New Round! Guess a number between 1 and 100");
        guessField.setText("");
        guessField.setEditable(true);
        guessButton.setEnabled(true);
    }

    private void checkGuess() {
        try {
            int guess = Integer.parseInt(guessField.getText());
            attemptsLeft--;

            if (guess == numberToGuess) {
                messageLabel.setText("✅ Correct! You guessed it!");
                roundsWon++;
                endRound();
            } else if (guess < numberToGuess) {
                messageLabel.setText("📉 Too low! Attempts left: " + attemptsLeft);
            } else {
                messageLabel.setText("📈 Too high! Attempts left: " + attemptsLeft);
            }

            if (attemptsLeft == 0 && guess != numberToGuess) {
                messageLabel.setText("❌ Out of attempts! Number was: " + numberToGuess);
                endRound();
            }

        } catch (NumberFormatException ex) {
            messageLabel.setText("⚠ Please enter a valid number!");
        }
    }

    private void endRound() {
        guessField.setEditable(false);
        guessButton.setEnabled(false);
        scoreLabel.setText("Score: " + roundsWon + " wins out of " + totalRounds + " rounds");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GuessTheNumberGUI game = new GuessTheNumberGUI();
            game.setVisible(true);
        });
    }
}
