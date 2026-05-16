package Sup;

class Parent
{
	//non-static variable
	String name="AA";
	
	
	
}

public class Son extends Parent

{
	//non-static variable
		String name="CC";
		
	Son()
	{
		System.out.println("son name: "+name);
		System.out.println("parent name: "+super.name);
	}

	public static void main(String[] args) {
		new Son();
	}

}
