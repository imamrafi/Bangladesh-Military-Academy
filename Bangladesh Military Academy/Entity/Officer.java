package Entity;

public class Officer extends Person {
    private String unit;

    public Officer() {
		
	}

    public Officer(String name, int age, String rank, String id, String unit) 
	{
        super(name, age, rank, id);
        this.unit = unit;
    }

    public String getUnit()
	{
		return unit;
	}
    public void setUnit(String unit)
	{
		this.unit = unit; 
	}

    public String getOfficer() {
        return super.getPerson() +
               "Unit: " + unit + "\n";
    }

    @Override
    public String toString() {
        return getOfficer();
    }
}
