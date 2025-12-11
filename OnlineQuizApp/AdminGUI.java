import javax.swing.*;

public class AdminGUI {
    private QuizManager manager;

    public AdminGUI(QuizManager manager) {
        this.manager = manager;
        showAdminPanel();
    }

    private void showAdminPanel() {
        JFrame frame = new JFrame("Admin Panel - Add Questions");
        frame.setSize(550, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JLabel qLabel = new JLabel("Question:"); qLabel.setBounds(20, 20, 100, 25); frame.add(qLabel);
        JTextField questionField = new JTextField(); questionField.setBounds(120, 20, 400, 25); frame.add(questionField);

        JLabel[] optionLabels = new JLabel[4];
        JTextField[] optionFields = new JTextField[4];
        for (int i = 0; i < 4; i++) {
            optionLabels[i] = new JLabel("Option " + (i + 1) + ":"); optionLabels[i].setBounds(20, 60 + i*40, 100, 25); frame.add(optionLabels[i]);
            optionFields[i] = new JTextField(); optionFields[i].setBounds(120, 60 + i*40, 400, 25); frame.add(optionFields[i]);
        }

        JLabel correctLabel = new JLabel("Correct Option (1-4):"); correctLabel.setBounds(20, 220, 150, 25); frame.add(correctLabel);
        JTextField correctField = new JTextField(); correctField.setBounds(180, 220, 50, 25); frame.add(correctField);

        JButton addBtn = new JButton("Add Question"); addBtn.setBounds(150, 270, 150, 30); frame.add(addBtn);

        addBtn.addActionListener(e -> {
            try {
                String qText = questionField.getText();
                String[] options = new String[4];
                for (int i = 0; i < 4; i++) options[i] = optionFields[i].getText();
                int correct = Integer.parseInt(correctField.getText());
                manager.addQuestion(new Question(qText, options, correct));
                JOptionPane.showMessageDialog(frame, "Question Added Successfully!");
                questionField.setText(""); for (int i = 0; i < 4; i++) optionFields[i].setText(""); correctField.setText("");
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(frame, "Please enter valid data!");
            }
        });

        frame.setVisible(true);
    }
}
