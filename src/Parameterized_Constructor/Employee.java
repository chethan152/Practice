package Parameterized_Constructor;

public class Employee {
	//Non static variable
	int eid;
	
	//Parameterised Constructor
	Employee(int id)
	{
		//local variable id assigned to non static variable eid=1234
		eid=id;
		
	}

	public static void main(String[] args) {
		
System.out.println("main");
Employee e1=new Employee(1234);
System.out.println(e1.eid);
	}

}
