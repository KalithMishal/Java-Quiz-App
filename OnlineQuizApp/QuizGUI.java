import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class QuizGUI {
    private QuizManager manager;
    private User user;
    private List<Question> questions;
    private int current = 0;
    private int score = 0;
    private int timeLeft = 20;
    private Timer timer;

    private JFrame frame;
    private JLabel qLabel, progressLabel, timerLabel;
    private JRadioButton[] optionButtons;
    private ButtonGroup bg;
    private JButton nextBtn;

    // Store shuffled options per question
    private List<List<String>> shuffledOptionsList;

    // Store user selections (index of option chosen per question)
    private List<Integer> userSelections;

    // ⭐ Constructor
    public QuizGUI(QuizManager manager, User user, List<Question> quizQuestions) {
        this.manager = manager;
        this.user = user;
        this.questions = quizQuestions; // Only 10 random questions

        if (questions.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No questions available.");
            return;
        }

        // Prepare shuffled options for each question
        shuffledOptionsList = new ArrayList<>();
        for (Question q : questions) {
            List<String> ops = new ArrayList<>(Arrays.asList(q.getOptions()));
            Collections.shuffle(ops);
            shuffledOptionsList.add(ops);
        }

        // Initialize user selections
        userSelections = new ArrayList<>();
        for (int i = 0; i < questions.size(); i++) userSelections.add(-1);

        setupGUI();
        loadQuestion();
        startTimer();
    }

    private void setupGUI() {
        frame = new JFrame("Online Quiz – Java Edition");
        frame.setSize(700, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // Center the main quiz window
        frame.setLocationRelativeTo(null);

        qLabel = new JLabel();
        qLabel.setBounds(50, 40, 600, 60);
        qLabel.setFont(new Font("Arial", Font.BOLD, 16));
        frame.add(qLabel);

        progressLabel = new JLabel();
        progressLabel.setBounds(500, 10, 200, 25);
        progressLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        frame.add(progressLabel);

        timerLabel = new JLabel("Time: 20s");
        timerLabel.setBounds(50, 10, 150, 25);
        timerLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        timerLabel.setForeground(Color.RED);
        frame.add(timerLabel);

        optionButtons = new JRadioButton[4];
        bg = new ButtonGroup();

        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JRadioButton();
            optionButtons[i].setBounds(50, 120 + i * 50, 600, 40);
            optionButtons[i].setFont(new Font("Arial", Font.PLAIN, 15));
            bg.add(optionButtons[i]);
            frame.add(optionButtons[i]);
        }

        nextBtn = new JButton("Next ➜");
        nextBtn.setBounds(260, 350, 160, 40);
        nextBtn.setFont(new Font("Arial", Font.BOLD, 15));
        nextBtn.setBackground(new Color(0, 85, 255));
        nextBtn.setForeground(Color.WHITE);
        frame.add(nextBtn);

        nextBtn.addActionListener(e -> {
            saveUserSelection();
            current++;

            if (current < questions.size()) {
                loadQuestion();
                resetTimer();
            } else {
                finishQuiz();
            }
        });

        frame.setVisible(true);
    }

    private void loadQuestion() {
        bg.clearSelection();
        Question q = questions.get(current);
        List<String> shuffled = shuffledOptionsList.get(current);

        qLabel.setText("<html>Q" + (current + 1) + ": " + q.getQuestionText() + "</html>");
        progressLabel.setText("Question " + (current + 1) + " of " + questions.size());

        for (int i = 0; i < 4; i++) {
            optionButtons[i].setText(shuffled.get(i));
        }

        // Restore previous selection if exists
        int selected = userSelections.get(current);
        if (selected != -1) optionButtons[selected].setSelected(true);
    }

    private void saveUserSelection() {
        int selected = -1;
        for (int i = 0; i < 4; i++) {
            if (optionButtons[i].isSelected()) {
                selected = i;
                break;
            }
        }
        userSelections.set(current, selected);

        // Update score immediately
        if (selected != -1) {
            Question q = questions.get(current);
            String chosenText = shuffledOptionsList.get(current).get(selected);
            String correctText = q.getOptions()[q.getCorrectOption() - 1];
            if (chosenText.equals(correctText)) score++;
        }
    }

    private void finishQuiz() {
        timer.stop();
        manager.saveScore(user.getName() + ": " + score + "/" + questions.size());

        // Build detailed summary
        StringBuilder result = new StringBuilder();
        result.append(user.getName()).append(", your score: ").append(score).append("/").append(questions.size()).append("\n\n");

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            List<String> shuffled = shuffledOptionsList.get(i);

            int selIndex = userSelections.get(i);
            String userAnswer = selIndex == -1 ? "Not Answered" : shuffled.get(selIndex);
            String correctAnswer = q.getOptions()[q.getCorrectOption() - 1];
            String mark = userAnswer.equals(correctAnswer) ? "✅ Correct" : "❌ Wrong";

            result.append("Q").append(i + 1).append(": ").append(q.getQuestionText()).append("\n");
            result.append("Your Answer: ").append(userAnswer).append("\n");
            result.append("Correct Answer: ").append(correctAnswer).append(" - ").append(mark).append("\n\n");
        }

        // Scrollable text area
        JTextArea textArea = new JTextArea(result.toString());
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new java.awt.Dimension(600, 400));

        // Center the summary dialog
        JOptionPane.showMessageDialog(frame, scrollPane, "Quiz Result & Answers", JOptionPane.INFORMATION_MESSAGE);

        frame.dispose();
        new ScoreBoard(manager);
    }

    private void startTimer() {
        timeLeft = 20;

        timer = new Timer(1000, e -> {
            timeLeft--;
            timerLabel.setText("Time: " + timeLeft + "s");

            if (timeLeft <= 0) {
                saveUserSelection();
                current++;

                if (current < questions.size()) {
                    loadQuestion();
                    resetTimer();
                } else {
                    finishQuiz();
                }
            }
        });

        timer.start();
    }

    private void resetTimer() {
        timeLeft = 20;
    }
}
