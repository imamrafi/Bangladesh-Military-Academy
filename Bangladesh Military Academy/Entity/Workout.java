package Entity;

public class Workout {
    private String workoutName;
    private int hours;

    public Workout()
	{
		
	}

    public Workout(String workoutName, int hours)
	{
        this.workoutName = workoutName;
        this.hours = hours;
    }

    public void setWorkoutName(String workoutName)
	{
        this.workoutName = workoutName;
    }

    public String getWorkoutName()
	{
        return workoutName;
    }

    public void setHours(int hours)
	{
        this.hours = hours;
    }

    public int getHours()
	{
        return hours;
    }

    public String getWorkout()
	{
        return "Workout: " + workoutName + "\n" +
               "Hours: " + hours + "\n";
    }

    @Override
    public String toString() 
	{
        return getWorkout();
    }
}
