
package elearningquizsystem;

public class Instructor extends User {

    public Instructor(String id, String name, String password) {
        super(id, name, password);
    }

    @Override
    public void showDashboard() {
        System.out.println("\n===== INSTRUCTOR DASHBOARD =====");
        System.out.println("Welcome, " + getName());
    }
}
