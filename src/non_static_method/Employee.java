package non_static_method;

public class Employee {
	
	//non-static variable
	String name;
	
	//non-static method
	public void details()
	{
		System.out.println("name: "+name);
	}

	public static void main(String[] args) {
		
System.out.println("main start");
Employee e1=new Employee();
Employee e2=new Employee();
e1.name="neha";
e2.name="sabari";
e1.details();
e2.details();

	}

}
