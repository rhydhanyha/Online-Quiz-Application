
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        User user = new Student(name);

        System.out.println("\nWelcome " + name + "!");
        user.displayRole();

        Quiz quiz = new Quiz();
        int score = 0;

        System.out.println("\n===== ONLINE QUIZ =====");

        for (int i = 0; i < quiz.getQuestions().size(); i++) {

            Question q = quiz.getQuestions().get(i);

            System.out.println("\n" + (i + 1) + ". " + q.getQuestion());

            String[] options = q.getOptions();

            for (int j = 0; j < options.length; j++) {
                System.out.println((j + 1) + ". " + options[j]);
            }

            System.out.print("Enter your answer (1-4): ");
            int answer = sc.nextInt();

            if (answer >= 1 && answer <= options.length) {
                if (q.checkAnswer(answer - 1)) {
                    System.out.println("Correct Answer!");
                    score++;
                } else {
                    System.out.println("Wrong Answer!");
                }
            } else {
                System.out.println("Invalid Answer!");
            }
        }

        Result result = new Result(score, quiz.getQuestions().size());
        result.displayResult();

        sc.close();
    }
}
