package Entity;

public class Cadet extends Person {
    private TrainingProgram trainingProgram;
    private Workout workout;

    public Cadet() {
		
	}

    public Cadet(String name, int age, String rank, String id,
		 TrainingProgram trainingProgram, Workout workout) 
	 {
        super(name, age, rank, id);
        this.trainingProgram = trainingProgram;
        this.workout = workout;
    }

    public void setTrainingProgram(TrainingProgram trainingProgram)
	{
        this.trainingProgram = trainingProgram;
    }

    public TrainingProgram getTrainingProgram()
	{
        return trainingProgram;
    }

    public void setWorkout(Workout workout)
	{
        this.workout = workout;
    }

    public Workout getWorkout() 
	{
        return workout;
    }

    @Override
    public void showPerson() {
        super.showPerson();
        if (trainingProgram != null) {
            System.out.println(trainingProgram.getTrainingProgram());
        }
        if (workout != null) {
            System.out.println(workout.getWorkout());
        }
    }

    public String getCadet() {
        String s = super.getPerson();
        if (trainingProgram != null) s += trainingProgram.getTrainingProgram();
        if (workout != null) s += workout.getWorkout();
        return s;
    }
    @Override
    public String toString() {
        return getCadet();
    }
}
