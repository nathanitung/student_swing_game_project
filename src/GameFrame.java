import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {
    private Player currentPlayer;
    private PlayerService playerService;
    private GameLogic gameLogic;
    private JButton[] buttons;
    private JLabel lblStatus;
    private boolean gameOver;

    public GameFrame(Player player) {
        this.currentPlayer = player;
        this.playerService = new PlayerService();
        this.gameLogic = new GameLogic();

        this.gameOver = false;

        setTitle("Tic Tac Toe - " + player.getUsername());
        setSize(400, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        lblStatus = new JLabel("Your turn (X)", SwingConstants.CENTER);
        lblStatus.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblStatus, BorderLayout.NORTH);

        JPanel boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(3, 3, 5, 5));
        boardPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Assume buttons[0] until buttons[8] represent the board cells.
        buttons = new JButton[9];
        for (int i = 0; i < buttons.length; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 40));
            boardPanel.add(buttons[i]);
        }

        add(boardPanel, BorderLayout.CENTER);

        for (int i = 0; i < buttons.length; i++) {
            final int index = i;
            buttons[i].addActionListener(e -> handlePlayerMove(index));
        }
    }

    private void handlePlayerMove(int index) {
        if (gameOver) {
            return;
        }

        // Ignore clicks on cells that are already taken or invalid.
        boolean moved = gameLogic.makeMove(index, 'X');
        if (!moved) {
            return;
        }
        buttons[index].setText("X");
        buttons[index].setEnabled(false);

        if (gameLogic.checkWinner('X')) {
            gameOver = true;
            disableAllButtons();
            finishGame("WIN");
            return;
        }

        if (gameLogic.isDraw()) {
            gameOver = true;
            disableAllButtons();
            finishGame("DRAW");
            return;
        }

        // Computer's turn
        int compIndex = gameLogic.computerMove();
        if (compIndex != -1) {
            gameLogic.makeMove(compIndex, 'O');
            buttons[compIndex].setText("O");
            buttons[compIndex].setEnabled(false);
        }

        if (gameLogic.checkWinner('O')) {
            gameOver = true;
            disableAllButtons();
            finishGame("LOSE");
            return;
        }

        if (gameLogic.isDraw()) {
            gameOver = true;
            disableAllButtons();
            finishGame("DRAW");
            return;
        }

        lblStatus.setText("Your turn (X)");
    }

    private void disableAllButtons() {
        for (JButton b : buttons) {
            b.setEnabled(false);
        }
    }

    private void finishGame(String result) {
        playerService.updateStatistics(currentPlayer, result);
        JOptionPane.showMessageDialog(this, "Game result: " + result);
        MainMenuFrame menuFrame = new MainMenuFrame(currentPlayer);
        menuFrame.setVisible(true);
        this.dispose();
    }
}