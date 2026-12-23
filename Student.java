
package elearningquizsystem;
import java.util.ArrayList;

public class Student extends User {

    private ArrayList<String> enrolledCourses;

    public Student(String id, String name, String password) {
        super(id, name, password);
        enrolledCourses = new ArrayList<>();
    }

    public void enrollCourse(String courseId) {
        if (!enrolledCourses.contains(courseId)) {
            enrolledCourses.add(courseId);
        }
    }

    public boolean isEnrolled(String courseId) {
        return enrolledCourses.contains(courseId);
    }

    public ArrayList<String> getEnrolledCourses() {
        return enrolledCourses;
    }

    @Override
    public void showDashboard() {
        System.out.println("\n===== STUDENT DASHBOARD =====");
        System.out.println("Welcome, " + getName());
    }
}
