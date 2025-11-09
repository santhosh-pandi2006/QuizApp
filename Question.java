package QuizzApp;

import java.util.List;

/**
 * Represents a single quiz question.
 * This class stores the question text, a list of multiple-choice options,
 * and the index of the correct answer.
 */
public class Question {
    private String questionText;
    private List<String> options;
    private int correctAnswerIndex; // 0-based index (e.g., 0 for the first option)

    /**
     * Constructs a new Question.
     * @param questionText The text of the question.
     * @param options A List of potential answers.
     * @param correctAnswerIndex The 0-based index of the correct answer in the options list.
     */
    public Question(String questionText, List<String> options, int correctAnswerIndex) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswerIndex = correctAnswerIndex;
    }

    // --- Getters ---

    public String getQuestionText() {
        return questionText;
    }

    public List<String> getOptions() {
        return options;
    }

    public int getCorrectAnswerIndex() {
        return correctAnswerIndex;
    }

    // --- Helper Methods ---

    /**
     * Displays the question and its options to the console.
     * Options are numbered starting from 1 for a user-friendly display.
     */
    public void displayQuestion() {
        System.out.println(questionText);
        for (int i = 0; i < options.size(); i++) {
            // Display options as 1., 2., 3., etc.
            System.out.println((i + 1) + ". " + options.get(i));
        }
    }

    /**
     * Checks if the user's provided answer is correct.
     * @param userAnswer The user's choice (1-based).
     * @return true if the answer is correct, false otherwise.
     */
    public boolean isCorrect(int userAnswer) {
        // 'userAnswer' is 1-based, our index is 0-based
        return (userAnswer - 1) == correctAnswerIndex;
    }
}