package Constructor_overchainning;

public class Employee {
	
	Employee(String name,int id)
	{
		System.out.println("Employee data");
		System.out.println("name: "+name);
		System.out.println("id: "+id);
	}
	
	Employee(String name,int id,double price)
	{
		this(name,id);
		System.out.println("price: "+price);
	}

	public static void main(String[] args) {
		System.out.println("start");
		new Employee("ch",1,10000);
		System.out.println("******");
		new Employee("gl",2,20000);
		System.out.println("End");
		

	}

}
