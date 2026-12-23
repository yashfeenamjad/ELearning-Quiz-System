
package elearningquizsystem;

public class MCQQuestion extends Question {

    private String[] options;
    private int correctOption;

    public MCQQuestion(String questionText, int marks,
                       String[] options, int correctOption) {
        super(questionText, marks);
        this.options = options;
        this.correctOption = correctOption;
    }

    @Override
    public void displayQuestion() {
        System.out.println(getQuestionText());

        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
    }

    @Override
    public boolean checkAnswer(int answer) {
        return answer == correctOption;
    }

    public String[] getOptions() {
        return options;
    }

    // Returns the correct option number
    public int getCorrectOption() {
        return correctOption;
    }
}
