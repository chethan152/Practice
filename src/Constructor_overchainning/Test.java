package Constructor_overchainning;

public class Test {
	
	Test()
	{
		System.out.println("no-arg constructor");
	}
	
	Test(String name)
	{
		this();
		System.out.println(name+" "+ "Constructor");
	}
	

	public static void main(String[] args) {
		System.out.println("start");
        new Test("parameterized");
        System.out.println("end");
	}

}
