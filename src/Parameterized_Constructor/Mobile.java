package Parameterized_Constructor;

public class Mobile {
	//Parameterized Constructor
	Mobile(int id,String name)
	{
		System.out.println("id: "+id);
		System.out.println("name: "+name);
		
	}

	public static void main(String[] args) {
		System.out.println("main");
		new Mobile(1,"ch");
		new Mobile(2,"cs");

	}

}
