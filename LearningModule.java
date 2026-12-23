
package elearningquizsystem;
import java.io.Serializable;
public class LearningModule implements Serializable {
    private String moduleTitle;
    private String description;

    public LearningModule(String moduleTitle, String description) {
        this.moduleTitle = moduleTitle;
        this.description = description;
    }

    public String getModuleTitle() {
        return moduleTitle;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "Module: " + moduleTitle
                + "\nDescription: " + description;
    }
}
