import javax.swing.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        QuizManager manager = new QuizManager();

        String[] options = {"Admin", "User"};
        int choice = JOptionPane.showOptionDialog(
                null,
                "Choose Role",
                "Professional Online Quiz",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
        );

        if (choice == 0) {
            new AdminGUI(manager);

        } else if (choice == 1) {

            String name = JOptionPane.showInputDialog("Enter your name:");
            if (name == null || name.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Name cannot be empty!");
                return;
            }

            // ⭐ Load ONLY 10 random questions
            List<Question> randomQuestions = manager.getRandomTenQuestions();

            new QuizGUI(manager, new User(name), randomQuestions);

        } else {
            System.exit(0);
        }
    }
}
