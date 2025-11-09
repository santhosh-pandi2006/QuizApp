package QuizzApp;
import java.util.Arrays;

public class QuizApplication {

    public static void main(String[] args) {
        // Create a new quiz manager
        Quiz quiz = new Quiz();

        // --- 10 Basic Java Questions ---

        // Q1: Fundamentals
        Question q1 = new Question(
            "1. Which keyword is used to prevent method overriding in Java?",
            Arrays.asList("static", "abstract", "final", "const"),
            2 // "final" is at index 2
        );

        // Q2: Data Types
        Question q2 = new Question(
            "2. Which of these is NOT a Java primitive data type?",
            Arrays.asList("int", "float", "String", "char"),
            2 // "String" is a class/object
        );

        // Q3: JVM
        Question q3 = new Question(
            "3. What does JVM stand for?",
            Arrays.asList("Java Virtual Machine", "Java Verification Module", "Joint Vector Model", "Just Valid Model"),
            0 // "Java Virtual Machine" is at index 0
        );
        
        // Q4: Inheritance
        Question q4 = new Question(
            "4. Which keyword is used to inherit a class?",
            Arrays.asList("implements", "extends", "inherits", "subclass"),
            1 // "extends" is at index 1
        );

        // Q5: Arrays
        Question q5 = new Question(
            "5. What is the index of the first element in a Java array?",
            Arrays.asList("1", "2", "0", "1.5"),
            2 // "0" is at index 2
        );
        
        // Q6: Method Overloading
        Question q6 = new Question(
            "6. Which concept allows a class to have multiple methods with the same name but different parameters?",
            Arrays.asList("Method Overriding", "Method Hiding", "Method Overloading", "Method Signature"),
            2 // "Method Overloading" is at index 2
        );

        // Q7: Main Method
        Question q7 = new Question(
            "7. Which modifier makes the main method accessible by the JVM without creating an instance of the class?",
            Arrays.asList("private", "protected", "static", "final"),
            2 // "static" is at index 2
        );

        // Q8: Object Creation
        Question q8 = new Question(
            "8. What is the operator used to create an object in Java?",
            Arrays.asList("create", "object", "new", "instance"),
            2 // "new" is at index 2
        );

        // Q9: Garbage Collection
        Question q9 = new Question(
            "9. What is responsible for automatically managing memory (freeing unused objects) in Java?",
            Arrays.asList("Memory Manager", "Garbage Collector", "Pointer Deallocator", "System Cleaner"),
            1 // "Garbage Collector" is at index 1
        );
        
        // Q10: Exceptions
        Question q10 = new Question(
            "10. Which block is used to enclose the code that might throw an exception?",
            Arrays.asList("catch", "throw", "try", "finally"),
            2 // "try" is at index 2
        );


        // Add all 10 questions to the quiz
        quiz.addQuestion(q1);
        quiz.addQuestion(q2);
        quiz.addQuestion(q3);
        quiz.addQuestion(q4);
        quiz.addQuestion(q5);
        quiz.addQuestion(q6);
        quiz.addQuestion(q7);
        quiz.addQuestion(q8);
        quiz.addQuestion(q9);
        quiz.addQuestion(q10);

        // Start the quiz
        System.out.println("Welcome to the 10-Question Basic Java Quiz!");
        System.out.println("=============================================");
        quiz.start();
    }
}
