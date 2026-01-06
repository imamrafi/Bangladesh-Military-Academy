package Entity;
public class TrainingProgram {
    private String programName;
    private int duration;

    public TrainingProgram(String programName, int duration) {
        this.programName = programName;
        this.duration = duration;
    }

    public String getProgramName() {
        return programName;
    }

    public int getDuration() {
        return duration;
    }

    public String getTrainingProgram() {
        return "Program: " + programName + "\n" +
               "Duration: " + duration + " months\n";
    }

    @Override
    public String toString() {
        return getTrainingProgram();
    }
}
