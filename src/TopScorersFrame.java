import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class TopScorersFrame extends JFrame {
    private JTable table;
    private PlayerService playerService;

    public TopScorersFrame() {
        playerService = new PlayerService();
        String[] columns = {"Username", "Wins", "Losses", "Draws", "Score"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        // Mengambil data Top 5 dari database
        ArrayList<Player> topPlayers = playerService.getTopFiveScorers();

        // Memasukkan baris data satu per satu
        for (Player p : topPlayers) {
            Object[] rowData = {p.getUsername(), p.getWins(), p.getLosses(), p.getDraws(), p.getScore()};
            model.addRow(rowData);
        }

        table = new JTable(model);
        add(new JScrollPane(table));

        setTitle("Top 5 Scorers");
        setSize(500, 300);
        setLocationRelativeTo(null);
    }
}