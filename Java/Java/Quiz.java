
import java.util.*;

public class Quiz {

    private List<Question> questions = new ArrayList<>();

    public Quiz() {

        questions.add(new Question(
            "Which language supports OOPS?",
            new String[]{"HTML", "Java", "CSS", "SQL"}, 1
        ));

        questions.add(new Question(
            "Which keyword is used for inheritance?",
            new String[]{"this", "static", "extends", "final"}, 2
        ));

        questions.add(new Question(
            "Which concept hides data?",
            new String[]{"Encapsulation", "Loop", "Array", "Method"}, 0
        ));
    }

    public List<Question> getQuestions() {
        return questions;
    }
}
