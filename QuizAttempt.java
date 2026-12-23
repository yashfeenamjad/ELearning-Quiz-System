
package elearningquizsystem;
import java.io.Serializable;
public class QuizAttempt implements Serializable {
    private String studentId;
    private String studentName;
    private String courseId;
    private String quizTitle;
    private Result result;

    public QuizAttempt(String studentId, String studentName,
                       String courseId, String quizTitle,
                       Result result) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.courseId = courseId;
        this.quizTitle = quizTitle;
        this.result = result;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getCourseId() {
        return courseId;
    }

    public String getQuizTitle() {
        return quizTitle;
    }

    public Result getResult() {
        return result;
    }

    public void displayAttempt() {

        System.out.println("\nStudent: " + studentName);
        System.out.println("Course ID: " + courseId);
        System.out.println("Quiz: " + quizTitle);

        result.displayResult();
    }
}
