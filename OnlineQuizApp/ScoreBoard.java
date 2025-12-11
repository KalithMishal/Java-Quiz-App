import javax.swing.*;
import java.awt.Font;   // <-- FIXED IMPORT (IMPORTANT)
import java.util.List;

public class ScoreBoard {

    public ScoreBoard(QuizManager manager) {
        JFrame frame = new JFrame("Leaderboard");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JLabel title = new JLabel("Leaderboard");
        title.setBounds(130, 10, 200, 30);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        frame.add(title);

        JTextArea area = new JTextArea();
        area.setBounds(50, 60, 300, 280);
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 14));
        frame.add(area);

        List<String> scores = manager.getScores();
        StringBuilder sb = new StringBuilder();

        for (String s : scores) {
            sb.append(s).append("\n");
        }

        area.setText(sb.toString());

        frame.setVisible(true);
    }
}
