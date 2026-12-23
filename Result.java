
package elearningquizsystem;
import java.io.Serializable;
public class Result implements Serializable {
    private int obtainedMarks;
    private int totalMarks;
    private double percentage;

    public Result(int obtainedMarks, int totalMarks) {
        this.obtainedMarks = obtainedMarks;
        this.totalMarks = totalMarks;

        if (totalMarks > 0) {
            percentage = (obtainedMarks * 100.0) / totalMarks;
        } else {
            percentage = 0;
        }
    }

    public int getObtainedMarks() {
        return obtainedMarks;
    }

    public int getTotalMarks() {
        return totalMarks;
    }

    public double getPercentage() {
        return percentage;
    }

    public void displayResult() {

        System.out.println("Obtained Marks: "
                + obtainedMarks + "/" + totalMarks);

        System.out.printf("Percentage: %.2f%%\n", percentage);
    }
}
