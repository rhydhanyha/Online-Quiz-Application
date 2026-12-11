
public class Result {

    private int score;
    private int totalQuestions;

    public Result(int score, int totalQuestions) {
        this.score = score;
        this.totalQuestions = totalQuestions;
    }

    public void displayResult() {
        double percentage =
            (score * 100.0) / totalQuestions;

        System.out.println("\n----- QUIZ RESULT -----");
        System.out.println("Score: " + score + "/" + totalQuestions);
        System.out.println("Percentage: " + percentage + "%");
    }
}
