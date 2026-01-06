package Entity;

public class Person{
	private String name;
	private int age;
	private String rank;
	private String id;

	public Person(){
		System.out.println("E-Person Created.");
	}

	public Person(String name, int age, String rank, String id){
		System.out.println("P-Person Created.");
		setName(name);
		setAge(age);
		setRank(rank);
		setId(id);
	}

	public void setName(String name){
		
		this.name = name; 
		
		}
	public String getName(){
		
		return name; 
		
		}

	public void setAge(int age){
		
		this.age = age;
		
		}
	public int getAge(){
		return age;
		}

	public void setRank(String rank){ 
		this.rank = rank;
	}
	
	public String getRank(){ 
	return rank; 
	}
	

	public void setId(String id){
		this.id = id;
		}
	public String getId(){
		return id;
		}

	public void showPerson(){
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
		System.out.println("Rank: "+rank);
		System.out.println("ID: "+id);
	}

	public String getPerson(){
		return  "Name: "+name+"\n"+
				"Age: "+age+"\n"+
				"Rank: "+rank+"\n"+
				"ID: "+id+"\n";
	}
	
	
}
