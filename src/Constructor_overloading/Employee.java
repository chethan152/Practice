package Constructor_overloading;

public class Employee {
	
//Constructor overloading based on order of occurance
	//Parameterized Constructor
	Employee(String name,int id)
	{
		System.out.println("Parameterized Constructor");
		System.out.println("name: "+name);
		System.out.println("id: "+id);
	}
	
	Employee(int id,String name)
	{
		System.out.println("name: "+name);
		System.out.println("id: "+id);
	}

	public static void main(String[] args) {
		//Creating an object for Employee class
		new Employee(1,"ch");
		new Employee("ds",2);

	}

}
