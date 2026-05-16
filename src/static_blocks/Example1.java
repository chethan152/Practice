package static_blocks;

public class Example1 {
	
	//Constructor
	Example1()
	{
		System.out.println("constructor");
	}
	
	//Non-static block
	{
		System.out.println("non-static block");
	}
	
	//Static block
	static
	{
		System.out.println("static block");
	}

	public static void main(String[] args) {
		System.out.println("main method start");
		new Example1();
		new Example1();

	}

}
