
package elearningquizsystem;

import java.util.ArrayList;
import java.io.*;
import java.nio.charset.StandardCharsets;

public class AppData {

    public static ArrayList<User> users = new ArrayList<>();
    public static ArrayList<Course> courses = new ArrayList<>();
    public static ArrayList<QuizAttempt> attempts = new ArrayList<>();

    private static final String FILE_NAME = "elearning_data.txt";

    // Save all application data in a text file
    public static void saveData() {

        try (PrintWriter output = new PrintWriter(
                new OutputStreamWriter(
                        new FileOutputStream(FILE_NAME),
                        StandardCharsets.UTF_8))) {

            // Save students and instructors
            for (User user : users) {

                if (user instanceof Student) {

                    Student student = (Student) user;

                    writeRecord(output, "STUDENT",
                            student.getId(),
                            student.getName(),
                            student.getPassword());

                    // Save student's enrolled courses
                    for (String courseId : student.getEnrolledCourses()) {
                        writeRecord(output, "ENROLL",
                                student.getId(), courseId);
                    }

                } else if (user instanceof Instructor) {

                    writeRecord(output, "INSTRUCTOR",
                            user.getId(),
                            user.getName(),
                            user.getPassword());
                }
            }

            // Save courses, modules and quizzes
            for (Course course : courses) {

                writeRecord(output, "COURSE",
                        course.getCourseId(),
                        course.getCourseName(),
                        course.getInstructorId());

                // Save learning modules
                for (LearningModule module : course.getModules()) {

                    writeRecord(output, "MODULE",
                            course.getCourseId(),
                            module.getModuleTitle(),
                            module.getDescription());
                }

                // Save quizzes
                for (Quiz quiz : course.getQuizzes()) {

                    writeRecord(output, "QUIZ",
                            course.getCourseId(),
                            quiz.getQuizTitle(),
                            String.valueOf(quiz.getTimeLimit()));

                    // Save quiz questions
                    for (Question question : quiz.getQuestions()) {

                        if (question instanceof MCQQuestion) {

                            MCQQuestion mcq = (MCQQuestion) question;
                            String[] options = mcq.getOptions();

                            String[] record = new String[7 + options.length];

                            record[0] = "QUESTION";
                            record[1] = course.getCourseId();
                            record[2] = quiz.getQuizTitle();
                            record[3] = question.getQuestionText();
                            record[4] = String.valueOf(question.getMarks());
                            record[5] = String.valueOf(mcq.getCorrectOption());
                            record[6] = String.valueOf(options.length);

                            for (int i = 0; i < options.length; i++) {
                                record[7 + i] = options[i];
                            }

                            writeRecord(output, record);
                        }
                    }
                }
            }

            // Save quiz attempts and results
            for (QuizAttempt attempt : attempts) {

                Result result = attempt.getResult();

                writeRecord(output, "ATTEMPT",
                        attempt.getStudentId(),
                        attempt.getStudentName(),
                        attempt.getCourseId(),
                        attempt.getQuizTitle(),
                        String.valueOf(result.getObtainedMarks()),
                        String.valueOf(result.getTotalMarks()));
            }

            System.out.println("Data saved successfully!");

        } catch (IOException e) {

            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // Load all application data from the text file
    public static void loadData() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        users.clear();
        courses.clear();
        attempts.clear();

        try (BufferedReader input = new BufferedReader(
                new InputStreamReader(
                        new FileInputStream(FILE_NAME),
                        StandardCharsets.UTF_8))) {

            String line;

            while ((line = input.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split("\\|", -1);

                // Load students
                if (data[0].equals("STUDENT")) {

                    Student student = new Student(
                            unescape(data[1]),
                            unescape(data[2]),
                            unescape(data[3]));

                    users.add(student);
                }

                // Load instructors
                else if (data[0].equals("INSTRUCTOR")) {

                    Instructor instructor = new Instructor(
                            unescape(data[1]),
                            unescape(data[2]),
                            unescape(data[3]));

                    users.add(instructor);
                }

                // Load enrolled courses
                else if (data[0].equals("ENROLL")) {

                    User user = findUser(unescape(data[1]));

                    if (user instanceof Student) {
                        Student student = (Student) user;
                        student.enrollCourse(unescape(data[2]));
                    }
                }

                // Load courses
                else if (data[0].equals("COURSE")) {

                    Course course = new Course(
                            unescape(data[1]),
                            unescape(data[2]),
                            unescape(data[3]));

                    courses.add(course);
                }

                // Load learning modules
                else if (data[0].equals("MODULE")) {

                    Course course = findCourse(unescape(data[1]));

                    if (course != null) {

                        LearningModule module = new LearningModule(
                                unescape(data[2]),
                                unescape(data[3]));

                        course.addModule(module);
                    }
                }

                // Load quizzes
                else if (data[0].equals("QUIZ")) {

                    Course course = findCourse(unescape(data[1]));

                    if (course != null) {

                        Quiz quiz = new Quiz(
                                unescape(data[2]),
                                Integer.parseInt(data[3]));

                        course.addQuiz(quiz);
                    }
                }

                // Load MCQ questions
                else if (data[0].equals("QUESTION")) {

                    Course course = findCourse(unescape(data[1]));

                    if (course != null) {

                        Quiz quiz = findQuiz(
                                course, unescape(data[2]));

                        if (quiz != null) {

                            String questionText = unescape(data[3]);
                            int marks = Integer.parseInt(data[4]);
                            int correctOption = Integer.parseInt(data[5]);
                            int optionCount = Integer.parseInt(data[6]);

                            String[] options = new String[optionCount];

                            for (int i = 0; i < optionCount; i++) {
                                options[i] = unescape(data[7 + i]);
                            }

                            MCQQuestion question = new MCQQuestion(
                                    questionText,
                                    marks,
                                    options,
                                    correctOption);

                            quiz.addQuestion(question);
                        }
                    }
                }

                // Load quiz attempts and results
                else if (data[0].equals("ATTEMPT")) {

                    int obtainedMarks = Integer.parseInt(data[5]);
                    int totalMarks = Integer.parseInt(data[6]);

                    Result result = new Result(
                            obtainedMarks, totalMarks);

                    QuizAttempt attempt = new QuizAttempt(
                            unescape(data[1]),
                            unescape(data[2]),
                            unescape(data[3]),
                            unescape(data[4]),
                            result);

                    attempts.add(attempt);
                }
            }

            System.out.println("Data loaded successfully!");

        } catch (Exception e) {

            System.out.println("Error loading data: " + e.getMessage());
        }
    }

    // Write one record in the text file
    private static void writeRecord(PrintWriter output, String... values) {

        for (int i = 0; i < values.length; i++) {

            if (i > 0) {
                output.print("|");
            }

            output.print(escape(values[i]));
        }

        output.println();
    }

    // Handle special characters in text
    private static String escape(String value) {

        return value.replace("\\", "\\\\")
                    .replace("|", "\\p")
                    .replace("\n", "\\n")
                    .replace("\r", "\\r");
    }

    // Restore special characters
    private static String unescape(String value) {

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < value.length(); i++) {

            char ch = value.charAt(i);

            if (ch == '\\' && i + 1 < value.length()) {

                i++;
                char next = value.charAt(i);

                if (next == 'n') {
                    result.append('\n');
                } else if (next == 'r') {
                    result.append('\r');
                } else if (next == 'p') {
                    result.append('|');
                } else if (next == '\\') {
                    result.append('\\');
                } else {
                    result.append(next);
                }

            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }

    // Find a user by ID
    public static User findUser(String id) {

        for (User user : users) {

            if (user.getId().equals(id)) {
                return user;
            }
        }

        return null;
    }

    // Find a course by ID
    public static Course findCourse(String id) {

        for (Course course : courses) {

            if (course.getCourseId().equals(id)) {
                return course;
            }
        }

        return null;
    }

    // Find a quiz inside a course
    private static Quiz findQuiz(Course course, String title) {

        for (Quiz quiz : course.getQuizzes()) {

            if (quiz.getQuizTitle().equals(title)) {
                return quiz;
            }
        }

        return null;
    }
}
