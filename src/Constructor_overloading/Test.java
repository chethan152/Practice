package Constructor_overloading;

public class Test {
	
	
	//no-arg constructor
	Test()
	{
		System.out.println("no-arg constructor");
	}
	
	//parameterized constructor
	Test(String name,int id)
	{
		this();
		System.out.println("parameterized constructor");
		System.out.println("name: "+name);
		System.out.println("id: "+id);
	}

	public static void main(String[] args) {
		
		System.out.println("start");
		
		
		

	}

}

