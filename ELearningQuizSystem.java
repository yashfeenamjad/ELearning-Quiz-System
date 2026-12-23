package elearningquizsystem;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ELearningQuizSystem extends JFrame {

    private JLabel heading;

    public ELearningQuizSystem() {

        setTitle("E-Learning and Online Quiz Management System");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        heading = new JLabel(
            "E-Learning and Online Quiz Management System",
            JLabel.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 20));

        JButton registerButton = new JButton("Register");
        JButton loginButton = new JButton("Login");
        JButton exitButton = new JButton("Exit");

        JPanel panel = new JPanel(new GridLayout(3, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 100, 40, 100));

        panel.add(registerButton);
        panel.add(loginButton);
        panel.add(exitButton);

        add(heading, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        registerButton.addActionListener(e -> registerUser());
        loginButton.addActionListener(e -> loginUser());

        exitButton.addActionListener(e -> {
            AppData.saveData();
            System.exit(0);
        });
    }


    private void registerUser() {

        try {

            String[] roles = {"Student", "Instructor"};

            String role = (String) JOptionPane.showInputDialog(
                this,
                "Select your role:",
                "Registration",
                JOptionPane.QUESTION_MESSAGE,
                null,
                roles,
                roles[0]
            );

            if (role == null) return;

            String id = JOptionPane.showInputDialog("Enter ID:");
            if (id == null || id.trim().isEmpty()) return;

            if (AppData.findUser(id) != null) {
                JOptionPane.showMessageDialog(this, "ID already exists!");
                return;
            }

            String name = JOptionPane.showInputDialog("Enter Name:");
            if (name == null || name.trim().isEmpty()) return;

            String password = JOptionPane.showInputDialog("Enter Password:");
            if (password == null || password.trim().isEmpty()) return;

            if (role.equals("Student")) {

                Student student = new Student(id, name, password);
                AppData.users.add(student);

            } else {

                Instructor instructor = new Instructor(id, name, password);
                AppData.users.add(instructor);
            }

            AppData.saveData();

            JOptionPane.showMessageDialog(
                this,
                role + " registered successfully!"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Registration Error: " + e.getMessage()
            );
        }
    }

    // ================= LOGIN =================

    private void loginUser() {

        try {

            String id = JOptionPane.showInputDialog("Enter your ID:");
            if (id == null || id.trim().isEmpty()) return;

            String password = JOptionPane.showInputDialog("Enter Password:");
            if (password == null || password.trim().isEmpty()) return;

            User user = AppData.findUser(id);

            if (user != null && user.getPassword().equals(password)) {

                JOptionPane.showMessageDialog(
                    this,
                    "Welcome, " + user.getName()
                );

                if (user instanceof Student) {
                    showStudentDashboard((Student) user);
                } else if (user instanceof Instructor) {
                    showInstructorDashboard((Instructor) user);
                }

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Invalid ID or Password!"
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Login Error: " + e.getMessage()
            );
        }
    }

    // ================= STUDENT DASHBOARD =================

    private void showStudentDashboard(Student student) {

        JFrame dashboard = new JFrame("Student Dashboard");

        dashboard.setSize(550, 450);
        dashboard.setLocationRelativeTo(this);
        dashboard.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel title = new JLabel(
            "Welcome Student: " + student.getName(),
            JLabel.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 18));

        JButton coursesButton = new JButton("View All Courses");
        JButton enrollButton = new JButton("Enroll in Course");
        JButton modulesButton = new JButton("View Learning Modules");
        JButton quizButton = new JButton("Attempt Quiz");
        JButton resultsButton = new JButton("View Results");
        JButton progressButton = new JButton("View Progress");
        JButton logoutButton = new JButton("Logout");

        JPanel panel = new JPanel(new GridLayout(7, 1, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 80, 15, 80));

        panel.add(coursesButton);
        panel.add(enrollButton);
        panel.add(modulesButton);
        panel.add(quizButton);
        panel.add(resultsButton);
        panel.add(progressButton);
        panel.add(logoutButton);

        dashboard.add(title, BorderLayout.NORTH);
        dashboard.add(panel, BorderLayout.CENTER);

        coursesButton.addActionListener(e -> viewAllCourses());

        enrollButton.addActionListener(e -> enrollCourse(student));

        modulesButton.addActionListener(e -> viewStudentModules(student));

        quizButton.addActionListener(e -> selectQuiz(student));

        resultsButton.addActionListener(e -> viewStudentResults(student));

        progressButton.addActionListener(e -> viewProgress(student));

        logoutButton.addActionListener(e -> dashboard.dispose());

        dashboard.setVisible(true);
    }


    private void showInstructorDashboard(Instructor instructor) {

        JFrame dashboard = new JFrame("Instructor Dashboard");

        dashboard.setSize(550, 400);
        dashboard.setLocationRelativeTo(this);
        dashboard.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel title = new JLabel(
            "Welcome Instructor: " + instructor.getName(),
            JLabel.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 18));

        JButton createCourseButton = new JButton("Create Course");
        JButton viewCoursesButton = new JButton("View My Courses");
        JButton moduleButton = new JButton("Add Learning Module");
        JButton quizButton = new JButton("Create Quiz");
        JButton logoutButton = new JButton("Logout");

        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 80, 15, 80));

        panel.add(createCourseButton);
        panel.add(viewCoursesButton);
        panel.add(moduleButton);
        panel.add(quizButton);
        panel.add(logoutButton);

        dashboard.add(title, BorderLayout.NORTH);
        dashboard.add(panel, BorderLayout.CENTER);

        createCourseButton.addActionListener(
            e -> createCourse(instructor)
        );

        viewCoursesButton.addActionListener(
            e -> viewInstructorCourses(instructor)
        );

        moduleButton.addActionListener(
            e -> addModule(instructor)
        );

        quizButton.addActionListener(
            e -> createQuiz(instructor)
        );

        logoutButton.addActionListener(e -> dashboard.dispose());

        dashboard.setVisible(true);
    }

    // ================= CREATE COURSE =================

    private void createCourse(Instructor instructor) {

        try {

            String id = JOptionPane.showInputDialog("Enter Course ID:");
            if (id == null || id.trim().isEmpty()) return;

            if (AppData.findCourse(id) != null) {
                JOptionPane.showMessageDialog(this, "Course ID already exists!");
                return;
            }

            String name = JOptionPane.showInputDialog("Enter Course Name:");
            if (name == null || name.trim().isEmpty()) return;

            Course course = new Course(id, name, instructor.getId());

            AppData.courses.add(course);
            AppData.saveData();

            JOptionPane.showMessageDialog(this, "Course created successfully!");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    // ================= VIEW INSTRUCTOR COURSES =================

    private void viewInstructorCourses(Instructor instructor) {

        StringBuilder text = new StringBuilder();

        for (Course course : AppData.courses) {

            if (course.getInstructorId().equals(instructor.getId())) {

                text.append(course.toString())
                    .append("\n----------------------\n");
            }
        }

        if (text.length() == 0) {
            text.append("You have not created any courses.");
        }

        showTextWindow("My Courses", text.toString());
    }

    // ================= VIEW ALL COURSES =================

    private void viewAllCourses() {

        StringBuilder text = new StringBuilder();

        for (Course course : AppData.courses) {

            text.append(course.toString())
                .append("\n----------------------\n");
        }

        if (text.length() == 0) {
            text.append("No courses available.");
        }

        showTextWindow("Available Courses", text.toString());
    }

    // ================= ENROLL COURSE =================

    private void enrollCourse(Student student) {

        try {

            if (AppData.courses.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No courses available.");
                return;
            }

            String[] courseOptions = new String[AppData.courses.size()];

            for (int i = 0; i < AppData.courses.size(); i++) {

                Course course = AppData.courses.get(i);

                courseOptions[i] =
                    course.getCourseId() + " - " + course.getCourseName();
            }

            String selected = (String) JOptionPane.showInputDialog(
                this,
                "Select Course:",
                "Course Enrollment",
                JOptionPane.QUESTION_MESSAGE,
                null,
                courseOptions,
                courseOptions[0]
            );

            if (selected == null) return;

            String courseId = selected.split(" - ")[0];

            if (student.isEnrolled(courseId)) {

                JOptionPane.showMessageDialog(
                    this,
                    "You are already enrolled in this course."
                );

                return;
            }

            student.enrollCourse(courseId);

            AppData.saveData();

            JOptionPane.showMessageDialog(
                this,
                "Course enrollment successful!"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    // ================= ADD LEARNING MODULE =================

    private void addModule(Instructor instructor) {

        try {

            ArrayList<Course> myCourses = new ArrayList<>();

            for (Course course : AppData.courses) {

                if (course.getInstructorId().equals(instructor.getId())) {
                    myCourses.add(course);
                }
            }

            if (myCourses.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Create a course first.");
                return;
            }

            Course course = selectCourse(myCourses);

            if (course == null) return;

            String title = JOptionPane.showInputDialog("Enter Module Title:");
            if (title == null || title.trim().isEmpty()) return;

            String description = JOptionPane.showInputDialog(
                "Enter Module Description:"
            );

            if (description == null || description.trim().isEmpty()) return;

            LearningModule module = new LearningModule(title, description);

            course.addModule(module);

            AppData.saveData();

            JOptionPane.showMessageDialog(
                this,
                "Learning module added successfully!"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    // ================= SELECT COURSE =================

    private Course selectCourse(ArrayList<Course> courses) {

        String[] options = new String[courses.size()];

        for (int i = 0; i < courses.size(); i++) {

            Course course = courses.get(i);

            options[i] =
                course.getCourseId() + " - " + course.getCourseName();
        }

        String selected = (String) JOptionPane.showInputDialog(
            this,
            "Select Course:",
            "Select Course",
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0]
        );

        if (selected == null) return null;

        String id = selected.split(" - ")[0];

        return AppData.findCourse(id);
    }

    // ================= VIEW STUDENT MODULES =================

    private void viewStudentModules(Student student) {

        ArrayList<Course> enrolled = new ArrayList<>();

        for (Course course : AppData.courses) {

            if (student.isEnrolled(course.getCourseId())) {
                enrolled.add(course);
            }
        }

        if (enrolled.isEmpty()) {
            JOptionPane.showMessageDialog(this, "You are not enrolled in any course.");
            return;
        }

        Course course = selectCourse(enrolled);

        if (course == null) return;

        StringBuilder text = new StringBuilder();

        text.append("Course: ")
            .append(course.getCourseName())
            .append("\n\n");

        for (LearningModule module : course.getModules()) {

            text.append(module.toString())
                .append("\n----------------------\n");
        }

        if (course.getModules().isEmpty()) {
            text.append("No learning modules available.");
        }

        showTextWindow("Learning Modules", text.toString());
    }

    // ================= CREATE QUIZ =================

    private void createQuiz(Instructor instructor) {

        try {

            ArrayList<Course> myCourses = new ArrayList<>();

            for (Course course : AppData.courses) {

                if (course.getInstructorId().equals(instructor.getId())) {
                    myCourses.add(course);
                }
            }

            if (myCourses.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Create a course first.");
                return;
            }

            Course course = selectCourse(myCourses);

            if (course == null) return;

            String title = JOptionPane.showInputDialog("Enter Quiz Title:");
            if (title == null || title.trim().isEmpty()) return;

            String time = JOptionPane.showInputDialog(
                "Enter Time Limit in Minutes:"
            );

            if (time == null) return;

            int minutes = Integer.parseInt(time);

            if (minutes <= 0) {
                JOptionPane.showMessageDialog(this, "Time must be greater than zero.");
                return;
            }

            Quiz quiz = new Quiz(title, minutes);

            String countInput = JOptionPane.showInputDialog(
                "How many MCQ questions?"
            );

            if (countInput == null) return;

            int count = Integer.parseInt(countInput);

            if (count <= 0 || count > 50) {
                JOptionPane.showMessageDialog(
                    this,
                    "Enter a number between 1 and 50."
                );
                return;
            }

            for (int i = 1; i <= count; i++) {

                String questionText = JOptionPane.showInputDialog(
                    "Enter Question " + i + ":"
                );

                if (questionText == null || questionText.trim().isEmpty()) {
                    return;
                }

                String[] options = new String[4];

                for (int j = 0; j < 4; j++) {

                    options[j] = JOptionPane.showInputDialog(
                        "Enter Option " + (j + 1) + ":"
                    );

                    if (options[j] == null || options[j].trim().isEmpty()) {
                        return;
                    }
                }

                String marksInput = JOptionPane.showInputDialog(
                    "Enter Marks for Question " + i + ":"
                );

                if (marksInput == null) return;

                int marks = Integer.parseInt(marksInput);

                if (marks <= 0) {
                    JOptionPane.showMessageDialog(this, "Marks must be positive.");
                    return;
                }

                String correctInput = JOptionPane.showInputDialog(
                    "Enter Correct Option Number (1-4):"
                );

                if (correctInput == null) return;

                int correct = Integer.parseInt(correctInput);

                if (correct < 1 || correct > 4) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Correct option must be between 1 and 4."
                    );
                    return;
                }

                MCQQuestion question = new MCQQuestion(
                    questionText,
                    marks,
                    options,
                    correct
                );

                quiz.addQuestion(question);
            }

            course.addQuiz(quiz);

            AppData.saveData();

            JOptionPane.showMessageDialog(
                this,
                "Quiz created successfully!"
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter valid numbers."
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Quiz Creation Error: " + e.getMessage()
            );
        }
    }

    // ================= SELECT QUIZ =================

    private void selectQuiz(Student student) {

        ArrayList<Course> enrolled = new ArrayList<>();

        for (Course course : AppData.courses) {

            if (student.isEnrolled(course.getCourseId())) {
                enrolled.add(course);
            }
        }

        if (enrolled.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Enroll in a course before attempting a quiz."
            );
            return;
        }

        Course course = selectCourse(enrolled);

        if (course == null) return;

        if (course.getQuizzes().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No quizzes available.");
            return;
        }

        String[] quizOptions = new String[course.getQuizzes().size()];

        for (int i = 0; i < course.getQuizzes().size(); i++) {

            Quiz quiz = course.getQuizzes().get(i);

            quizOptions[i] = quiz.getQuizTitle();
        }

        String selected = (String) JOptionPane.showInputDialog(
            this,
            "Select Quiz:",
            "Available Quizzes",
            JOptionPane.QUESTION_MESSAGE,
            null,
            quizOptions,
            quizOptions[0]
        );

        if (selected == null) return;

        Quiz quiz = null;

        for (Quiz q : course.getQuizzes()) {

            if (q.getQuizTitle().equals(selected)) {
                quiz = q;
                break;
            }
        }

        if (quiz != null) {
            startQuiz(student, course, quiz);
        }
    }

    // ================= START TIMED QUIZ =================

    private void startQuiz(Student student, Course course, Quiz quiz) {

        try {

            if (quiz.getQuestions().isEmpty()) {
                JOptionPane.showMessageDialog(this, "This quiz has no questions.");
                return;
            }

            JFrame quizWindow = new JFrame(quiz.getQuizTitle());

            quizWindow.setSize(650, 600);
            quizWindow.setLocationRelativeTo(this);
            quizWindow.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            JPanel mainPanel = new JPanel();
            mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

            JLabel timerLabel = new JLabel();
            timerLabel.setFont(new Font("Arial", Font.BOLD, 18));

            timerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            mainPanel.add(timerLabel);

            ArrayList<ButtonGroup> groups = new ArrayList<>();

            for (int i = 0; i < quiz.getQuestions().size(); i++) {

                Question question = quiz.getQuestions().get(i);

                if (!(question instanceof MCQQuestion)) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Only MCQ questions are supported."
                    );
                    return;
                }

                MCQQuestion mcq = (MCQQuestion) question;

                JPanel questionPanel = new JPanel();
                questionPanel.setLayout(new BoxLayout(questionPanel, BoxLayout.Y_AXIS));

                questionPanel.setBorder(
                    BorderFactory.createTitledBorder(
                        "Question " + (i + 1) +
                        " (" + question.getMarks() + " Marks)"
                    )
                );

                JLabel questionLabel = new JLabel(question.getQuestionText());

                questionPanel.add(questionLabel);

                ButtonGroup group = new ButtonGroup();

                String[] options = mcq.getOptions();

                for (int j = 0; j < options.length; j++) {

                    JRadioButton option = new JRadioButton(
                        (j + 1) + ". " + options[j]
                    );

                    option.setActionCommand(String.valueOf(j + 1));

                    group.add(option);
                    questionPanel.add(option);
                }

                groups.add(group);
                mainPanel.add(questionPanel);
            }

            JScrollPane scrollPane = new JScrollPane(mainPanel);

            JButton submitButton = new JButton("Submit Quiz");

            JPanel bottomPanel = new JPanel();
            bottomPanel.add(submitButton);

            quizWindow.add(scrollPane, BorderLayout.CENTER);
            quizWindow.add(bottomPanel, BorderLayout.SOUTH);

            int[] remainingSeconds = {quiz.getTimeLimit() * 60};
            boolean[] submitted = {false};

            Timer timer = new Timer(1000, e -> {

                int minutes = remainingSeconds[0] / 60;
                int seconds = remainingSeconds[0] % 60;

                timerLabel.setText(
                    String.format("Time Remaining: %02d:%02d", minutes, seconds)
                );

                remainingSeconds[0]--;

                if (remainingSeconds[0] < 0) {
                    ((Timer) e.getSource()).stop();
                    submitQuiz(student, course, quiz, groups, submitted, quizWindow);
                }
            });

            submitButton.addActionListener(e -> {

                timer.stop();

                submitQuiz(
                    student,
                    course,
                    quiz,
                    groups,
                    submitted,
                    quizWindow
                );
            });

            quizWindow.setVisible(true);
            timer.start();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Quiz Error: " + e.getMessage()
            );
        }
    }

    // ================= SUBMIT QUIZ =================

    private void submitQuiz(
        Student student,
        Course course,
        Quiz quiz,
        ArrayList<ButtonGroup> groups,
        boolean[] submitted,
        JFrame quizWindow
    ) {

        if (submitted[0]) return;

        submitted[0] = true;

        int obtainedMarks = 0;
        int totalMarks = quiz.calculateTotalMarks();

        for (int i = 0; i < quiz.getQuestions().size(); i++) {

            Question question = quiz.getQuestions().get(i);

            ButtonGroup group = groups.get(i);

            if (group.getSelection() != null) {

                int answer = Integer.parseInt(
                    group.getSelection().getActionCommand()
                );

                if (question.checkAnswer(answer)) {
                    obtainedMarks += question.getMarks();
                }
            }
        }

        Result result = new Result(obtainedMarks, totalMarks);

        QuizAttempt attempt = new QuizAttempt(
            student.getId(),
            student.getName(),
            course.getCourseId(),
            quiz.getQuizTitle(),
            result
        );

        AppData.attempts.add(attempt);

        AppData.saveData();

        quizWindow.dispose();

        JOptionPane.showMessageDialog(
            this,
            "Quiz Submitted!\n\n" +
            "Obtained Marks: " + result.getObtainedMarks() +
            "/" + result.getTotalMarks() +
            "\nPercentage: " +
            String.format("%.2f", result.getPercentage()) + "%"
        );
    }

    // ================= VIEW RESULTS =================

    private void viewStudentResults(Student student) {

        StringBuilder text = new StringBuilder();

        for (QuizAttempt attempt : AppData.attempts) {

            if (attempt.getStudentId().equals(student.getId())) {

                Result result = attempt.getResult();

                text.append("Course ID: ")
                    .append(attempt.getCourseId())
                    .append("\nQuiz: ")
                    .append(attempt.getQuizTitle())
                    .append("\nMarks: ")
                    .append(result.getObtainedMarks())
                    .append("/")
                    .append(result.getTotalMarks())
                    .append("\nPercentage: ")
                    .append(String.format("%.2f", result.getPercentage()))
                    .append("%\n----------------------\n");
            }
        }

        if (text.length() == 0) {
            text.append("You have not attempted any quizzes yet.");
        }

        showTextWindow("My Results", text.toString());
    }

    // ================= VIEW PROGRESS =================

    private void viewProgress(Student student) {

        int enrolledCount = student.getEnrolledCourses().size();
        int quizCount = 0;

        for (QuizAttempt attempt : AppData.attempts) {

            if (attempt.getStudentId().equals(student.getId())) {
                quizCount++;
            }
        }

        String message =
            "Student Progress\n\n" +
            "Enrolled Courses: " + enrolledCount +
            "\nQuizzes Attempted: " + quizCount;

        JOptionPane.showMessageDialog(this, message);
    }

    // ================= SHOW TEXT WINDOW =================

    private void showTextWindow(String title, String content) {

        JFrame window = new JFrame(title);

        window.setSize(500, 400);
        window.setLocationRelativeTo(this);

        JTextArea area = new JTextArea(content);

        area.setEditable(false);
        area.setFont(new Font("Arial", Font.PLAIN, 14));

        window.add(new JScrollPane(area));

        window.setVisible(true);
    }

    // ================= MAIN METHOD =================

public static void main(String[] args) {

    // Load previously saved data from TXT file
    AppData.loadData();

    // Open the application GUI
    SwingUtilities.invokeLater(new Runnable() {

        @Override
        public void run() {
            new ELearningQuizSystem().setVisible(true);
        }
    });
}
}   

