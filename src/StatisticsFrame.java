import javax.swing.*;
import java.awt.*;

public class StatisticsFrame extends JFrame {
    private Player currentPlayer;

    private JLabel lblUsername;
    private JLabel lblWins;
    private JLabel lblLosses;
    private JLabel lblDraws;
    private JLabel lblScore;
    private JButton btnBack;

    public StatisticsFrame(Player player) {
        this.currentPlayer = player;

        setTitle("My Statistics");
        setSize(300, 250);
        setLayout(new GridLayout(6, 1, 10, 10));
        setLocationRelativeTo(null);

        lblUsername = new JLabel("  Username: " + currentPlayer.getUsername());
        lblWins     = new JLabel("  Wins: " + currentPlayer.getWins());
        lblLosses   = new JLabel("  Losses: " + currentPlayer.getLosses());
        lblDraws    = new JLabel("  Draws: " + currentPlayer.getDraws());
        lblScore    = new JLabel("  Total Score: " + currentPlayer.getScore());

        btnBack = new JButton("Back to Main Menu");

        add(lblUsername);
        add(lblWins);
        add(lblLosses);
        add(lblDraws);
        add(lblScore);
        add(btnBack);

        btnBack.addActionListener(e -> {
            this.dispose();
        });
    }
}