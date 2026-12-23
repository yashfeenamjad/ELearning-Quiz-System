
package elearningquizsystem;
import java.io.Serializable;
public abstract class Question implements Serializable {
    private String questionText;
    private int marks;

    public Question(String questionText, int marks) {
        this.questionText = questionText;
        this.marks = marks;
    }

    public String getQuestionText() {
        return questionText;
    }

    public int getMarks() {
        return marks;
    }

    public abstract void displayQuestion();

    public abstract boolean checkAnswer(int answer);
}
