package Constructor_overchainning;

public class Employee1 {
	
	//Use this() statement
	Employee1(String name,int id)
	{
		System.out.println("name: "+name);
		System.out.println("id: "+id);
	}

	Employee1(String name,int id,double salary)
	{
		this(name,id);
		System.out.println("salary: "+salary);
	}
	public static void main(String[] args) {
		//Creating an object for Employee class
		
     new Employee1("chethan",1,20000);
     new Employee1("ch",2,200000);
	}

}
