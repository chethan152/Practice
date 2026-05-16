package Blocks;

public class Example1 {
	
	
	//Constructor
	Example1()
	{
		System.out.println("Constructor");
	}
	
	//static block
	static
	{
		System.out.println("static block");
	}
	
	
	//non-static block
	{
		System.out.println("non-static block");
	}
	
	public static void main(String[] args)
	{
		System.out.println("Main method");
		new Example1();
		
	}

}


