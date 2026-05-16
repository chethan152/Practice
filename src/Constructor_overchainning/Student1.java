package Constructor_overchainning;

public class Student1 {
	
	Student1()
	{
		System.out.println("Student info: ");
	}

	Student1(String name,int id)
	{
		this();
		System.out.println("name: "+name);
		System.out.println("id: "+id);
	}
	
	public static void main(String[] args) {
		System.out.println("start");
		new Student1("ch",1);
        System.out.println("end");
	}

}
