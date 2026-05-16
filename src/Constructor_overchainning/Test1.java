package Constructor_overchainning;

public class Test1 {
	
	Test1()
	{
		System.out.println("No-arg Constructor");
	}
	
	Test1(String name)
	{
		this();
		System.out.println(name+"Constructor");
	}

	public static void main(String[] args) {
		System.out.println("start");
		new Test1("Parameterized");
		System.out.println("end");

	}

}
