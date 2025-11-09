package QuizzApp;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Manages the quiz logic.
 * This class holds a list of questions, controls the flow of the quiz,
 * tracks the score, and handles user input.
 */
public class Quiz {
    private List<Question> questions;
    private int score;

    public Quiz() {
        this.questions = new ArrayList<>();
        this.score = 0;
    }

    /**
     * Adds a Question object to the quiz.
     * @param question The question to add.
     */
    public void addQuestion(Question question) {
        this.questions.add(question);
    }

    /**
     * Starts the quiz. It iterates through all questions, prompts the user,
     * checks the answers, and displays the final score.
     */
    public void start() {
        Scanner scanner = new Scanner(System.in);
        
        // Iterate through each question
        for (Question q : questions) {
            q.displayQuestion();
            int userAnswer = getUserAnswer(scanner, q.getOptions().size());
            
            if (q.isCorrect(userAnswer)) {
                System.out.println("Correct!");
                score++;
            } else {
                // Provides feedback with the correct answer
                System.out.println("Wrong! The correct answer was: " + (q.getCorrectAnswerIndex() + 1) + ". " + q.getOptions().get(q.getCorrectAnswerIndex()));
            }
            System.out.println("----------------------------------------");
        }

        // Display final results
        System.out.println("Quiz finished!");
        System.out.println("Your final score is: " + score + " out of " + questions.size());
        
        scanner.close(); // Close the scanner when done
    }

    /**
     * A private helper method to get and validate user input.
     * It ensures the user enters a number within the valid range of options.
     * @param scanner The Scanner object to read input.
     * @param numOptions The number of available options for the current question.
     * @return A validated, 1-based integer representing the user's choice.
     */
    private int getUserAnswer(Scanner scanner, int numOptions) {
        int choice = -1;
        while (choice < 1 || choice > numOptions) {
            try {
                System.out.print("Enter your choice (1-" + numOptions + "): ");
                choice = scanner.nextInt();
                
                if (choice < 1 || choice > numOptions) {
                    System.out.println("Invalid choice. Please enter a number between 1 and " + numOptions + ".");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Important: clears the invalid input from the scanner
            }
        }
        return choice;
    }
}