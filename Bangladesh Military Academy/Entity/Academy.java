package Entity;
import java.util.ArrayList;

public class Academy {
    private ArrayList<Person> members;

    public Academy() {
        members = new ArrayList<>();
		
    }

    public void addMember(Person p) {
        members.add(p);
		
    }

    public Person searchById(String id) {
		
        for (Person p : members) 
		{
		if (p.getId().equals(id))
			{
                return p;
            }
        }
		
        return null;
    }

    public void removeById(String id)
	{
        Person p = searchById(id);
        if (p != null)
			{
            members.remove(p);
        }
    }

    public ArrayList<Person> getMembers() {
        return members;
    }
}
