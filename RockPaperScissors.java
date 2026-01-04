import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import javax.swing.*;

public class RockPaperScissors {

    static int playerScore = 0;
    static int computerScore = 0;
    static String playerName = "Player";

    public static void main(String[] args) {

        // -------- ASK PLAYER NAME --------
        playerName = JOptionPane.showInputDialog(
                null,
                "Enter your name:",
                "Player Name",
                JOptionPane.QUESTION_MESSAGE
        );

        if (playerName == null || playerName.trim().isEmpty()) {
            playerName = "Player";
        }

        JFrame frame = new JFrame("Rock Paper Scissors 🎮");
        frame.setSize(520, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(new Color(240, 248, 255));

        // ---------- TITLE ----------
        JLabel title = new JLabel("Rock Paper Scissors", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        frame.add(title, BorderLayout.NORTH);

        // ---------- RESULT ----------
        JLabel resultLabel = new JLabel("Choose your move!", JLabel.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 18));
        frame.add(resultLabel, BorderLayout.CENTER);

        // ---------- SCORE ----------
        JLabel scoreLabel = new JLabel(playerName + ": 0 | Computer: 0", JLabel.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 16));

        // ---------- BUTTON PANEL ----------
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 248, 255));

        Font buttonFont = new Font("Segoe UI Emoji", Font.BOLD, 26);

        JButton rockBtn = new JButton("<html><center>🪨<br>Rock</center></html>");
        JButton paperBtn = new JButton("<html><center>📄<br>Paper</center></html>");
        JButton scissorsBtn = new JButton("<html><center>✂️<br>Scissors</center></html>");

        JButton[] buttons = { rockBtn, paperBtn, scissorsBtn };

        for (JButton btn : buttons) {
            btn.setFont(buttonFont);
            btn.setPreferredSize(new Dimension(130, 90));
            buttonPanel.add(btn);
        }

        // ---------- BOTTOM PANEL ----------
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(new Color(240, 248, 255));
        bottomPanel.add(buttonPanel, BorderLayout.CENTER);
        bottomPanel.add(scoreLabel, BorderLayout.SOUTH);

        frame.add(bottomPanel, BorderLayout.SOUTH);

        // ---------- GAME LOGIC ----------
        Random random = new Random();
        String[] choices = { "Rock", "Paper", "Scissors" };

        ActionListener gameLogic = e -> {

            String playerChoice = "";
            if (e.getSource() == rockBtn) playerChoice = "Rock";
            if (e.getSource() == paperBtn) playerChoice = "Paper";
            if (e.getSource() == scissorsBtn) playerChoice = "Scissors";

            String computerChoice = choices[random.nextInt(3)];

            if (playerChoice.equals(computerChoice)) {
                resultLabel.setText("🤝 Draw! Both chose " + playerChoice);
            }
            else if (
                (playerChoice.equals("Rock") && computerChoice.equals("Scissors")) ||
                (playerChoice.equals("Paper") && computerChoice.equals("Rock")) ||
                (playerChoice.equals("Scissors") && computerChoice.equals("Paper"))
            ) {
                playerScore++;
                resultLabel.setText("🎉 " + playerName + " wins! " + playerChoice + " beats " + computerChoice);
            }
            else {
                computerScore++;
                resultLabel.setText("😢 Computer wins! " + computerChoice + " beats " + playerChoice);
            }

            scoreLabel.setText(playerName + ": " + playerScore + " | Computer: " + computerScore);

            // ---------- WIN EFFECT ----------
            if (playerScore >= 5) {
                JOptionPane.showMessageDialog(frame,
                        "🎊 WOWWWW " + playerName + " WINS THE GAME! 🎊",
                        "YOU WIN",
                        JOptionPane.INFORMATION_MESSAGE);
                resetGame(scoreLabel, resultLabel);
            }

            if (computerScore >= 5) {
                JOptionPane.showMessageDialog(frame,
                        "💻 Computer Wins! Try Again 😄",
                        "GAME OVER",
                        JOptionPane.WARNING_MESSAGE);
                resetGame(scoreLabel, resultLabel);
            }
        };

        rockBtn.addActionListener(gameLogic);
        paperBtn.addActionListener(gameLogic);
        scissorsBtn.addActionListener(gameLogic);

        frame.setVisible(true);
    }

    // ---------- RESET ----------
    static void resetGame(JLabel scoreLabel, JLabel resultLabel) {
        playerScore = 0;
        computerScore = 0;
        scoreLabel.setText(playerName + ": 0 | Computer: 0");
        resultLabel.setText("New Game! Choose your move 🎮");
    }
}
