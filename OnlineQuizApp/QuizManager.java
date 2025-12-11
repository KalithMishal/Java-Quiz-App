import java.io.*;
import java.util.*;

public class QuizManager {
    private List<Question> questions;
    private List<String> scores;

    public QuizManager() {
        questions = new ArrayList<>();
        scores = new ArrayList<>();
        loadQuestions();
        loadScores();
    }

    // Add a question
    public void addQuestion(Question q) {
        questions.add(q);
        saveQuestions();
    }

    // Return all questions
    public List<Question> getQuestions() {
        return questions;
    }

    // ⭐ NEW: Return 10 random questions for quiz
    public List<Question> getRandomTenQuestions() {
        List<Question> copy = new ArrayList<>(questions);
        Collections.shuffle(copy); // Shuffle all questions

        // Return first 10, or less if not enough questions
        int limit = Math.min(copy.size(), 10);
        return copy.subList(0, limit);
    }

    // Save score
    public void saveScore(String userScore) {
        scores.add(userScore);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("data/scores.txt", true))) {
            bw.write(userScore);
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error saving score.");
        }
    }

    // Return all scores
    public List<String> getScores() {
        return scores;
    }

    // Save question list to file
    private void saveQuestions() {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("data/questions.txt"))) {
            oos.writeObject(questions);
        } catch (IOException e) {
            System.out.println("Error saving questions.");
        }
    }

    // Load questions from file
    @SuppressWarnings("unchecked")
    private void loadQuestions() {
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream("data/questions.txt"))) {

            questions = (List<Question>) ois.readObject();

        } catch (Exception e) {
            questions = new ArrayList<>();
        }
    }

    // Load scores from file
    private void loadScores() {
        try (BufferedReader br = new BufferedReader(new FileReader("data/scores.txt"))) {
            String line;
            while ((line = br.readLine()) != null) scores.add(line);

        } catch (Exception e) {
            scores = new ArrayList<>();
        }
    }
}
