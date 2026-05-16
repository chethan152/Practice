package Method_overloading;

public class Person {
	//static method
	
	public static void details(int n,String name)
	{
		System.out.println(name);
		System.out.println(n);
	}
	
	public static void details(String name)
	{
		System.out.println(name);
		//System.out.println(n);
	}

	public static void main(String[] args) {
		details("Lavish");
		details(18,"lav");

	}

}
