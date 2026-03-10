import java.util.*;
import java.io.*;

public class QuizService {

    ArrayList<Questions> questions = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public QuizService() {

        questions.add(new Questions(1,
                "Which language is used for Android development?",
                "Java", "Python", "C++", "Swift", 'A'));

        questions.add(new Questions(2,
                "Which keyword is used to inherit a class in Java?",
                "this", "super", "extends", "implements", 'C'));

        questions.add(new Questions(3,
                "Which collection stores dynamic elements?",
                "Array", "ArrayList", "Set", "Map", 'B'));

        questions.add(new Questions(4,
                "Which company developed Java?",
                "Sun Microsystems", "Microsoft", "Apple", "IBM", 'A'));
    }

    public void startQuiz() {

        int score = 0;

        System.out.println("===== ONLINE QUIZ SYSTEM =====");

        for (Questions q : questions) {

            System.out.println("\nQuestion " + q.getQuestionId());
            System.out.println(q.getQuestion());

            System.out.println("A. " + q.getOptionA());
            System.out.println("B. " + q.getOptionB());
            System.out.println("C. " + q.getOptionC());
            System.out.println("D. " + q.getOptionD());

            System.out.print("Enter your answer (A/B/C/D): ");
            char answer = sc.next().toUpperCase().charAt(0);

            if (answer == q.getCorrectAnswer()) {
                score++;
            }
        }

        showResult(score);
        saveResult(score);
    }

    public void showResult(int score) {

        System.out.println("\n===== QUIZ RESULT =====");
        System.out.println("Total Questions: " + questions.size());
        System.out.println("Your Score: " + score);
    }

    public void saveResult(int score) {

        try {
            FileWriter writer = new FileWriter("QuizResult.txt", true);

            writer.write("Score: " + score + "/" + questions.size() + "\n");
            writer.write("-------------------\n");

            writer.close();

            System.out.println("Result saved in QuizResult.txt");

        } catch (IOException e) {
            System.out.println("Error saving result.");
        }
    }
}