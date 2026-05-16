package Constructor_overchainning;

public class Student {
	
	//non-static variables
	String name;
	int id;
	
	//static variables
	static String batch="e193";
	static String subject="Core java";
	
	Student(String name)
	{
		this.name=name;
	}
	
	Student(String name,int id)
	{
		this(name);
		this.id=id;
	}
	
	public void details()
	{
		System.out.println("name: "+name);
		System.out.println("id: "+id);
		System.out.println("batch: "+batch);
		System.out.println("subject: "+subject);
	}

	public static void main(String[] args) {
		System.out.println("start");
		Student s1=new Student("raj",12);
		Student s2=new Student("usha");
		s1.details();
		s2.details();
		

	}

}
