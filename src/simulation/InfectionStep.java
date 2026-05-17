package simulation;
public class InfectionStep {
    private int stepNumber;
    private String title;
    private String description;

    public InfectionStep(int stepNumber, String title, String description) {
        this.stepNumber = stepNumber;
        this.title = title;
        this.description = description;
    }

    public int getStepNumber() {
        return stepNumber;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return stepNumber + ". " + title + ": " + description;
    }
}