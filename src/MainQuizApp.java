import java.util.Scanner;

public class MainQuizApp {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        QuizService quiz = new QuizService();

        System.out.println("Press Enter to Start the Quiz...");
        s.nextLine();

        quiz.startQuiz();
    }
}
