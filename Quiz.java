
package elearningquizsystem;
import java.io.Serializable;
import java.util.ArrayList;

public class Quiz implements Serializable {
    private String quizTitle;
    private int timeLimit;
    private ArrayList<Question> questions;

    public Quiz(String quizTitle, int timeLimit) {
        this.quizTitle = quizTitle;
        this.timeLimit = timeLimit;
        questions = new ArrayList<>();
    }

    public void addQuestion(Question question) {
        questions.add(question);
    }

    public String getQuizTitle() {
        return quizTitle;
    }

    public int getTimeLimit() {
        return timeLimit;
    }

    public ArrayList<Question> getQuestions() {
        return questions;
    }

    public int calculateTotalMarks() {

        int total = 0;

        for (Question q : questions) {
            total += q.getMarks();
        }

        return total;
    }
}
