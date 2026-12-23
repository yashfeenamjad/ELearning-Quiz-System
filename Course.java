
package elearningquizsystem;
import java.io.Serializable;
import java.util.ArrayList;

public class Course implements Serializable {
    private String courseId;
    private String courseName;
    private String instructorId;

    private ArrayList<LearningModule> modules;
    private ArrayList<Quiz> quizzes;

    public Course(String courseId, String courseName,
                  String instructorId) {

        this.courseId = courseId;
        this.courseName = courseName;
        this.instructorId = instructorId;

        modules = new ArrayList<>();
        quizzes = new ArrayList<>();
    }

    public String getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getInstructorId() {
        return instructorId;
    }

    public ArrayList<LearningModule> getModules() {
        return modules;
    }

    public ArrayList<Quiz> getQuizzes() {
        return quizzes;
    }

    public void addModule(LearningModule module) {
        modules.add(module);
    }

    public void addQuiz(Quiz quiz) {
        quizzes.add(quiz);
    }

    @Override
    public String toString() {
        return "Course ID: " + courseId
                + "\nCourse Name: " + courseName
                + "\nInstructor ID: " + instructorId;
    }
}
