package Hierarchical_inheritance;

class Device
{
	String brand="Samsung";
}

class Mobile1 extends Device
{
	String name1="s1";
}

class Mobile2 extends Device
{
	String name2="s2";
}

public class Test {

	public static void main(String[] args) 
	{
		//Creating an object for Mobile1 class
		Mobile1 m1=new Mobile1();
		System.out.println("Mobile1: "+m1.name1);
		System.out.println("Brand: "+m1.brand);
		System.out.println("*********");
		//Creating an object for Mobile2 class
		Mobile2 m2=new Mobile2();
		System.out.println("Mobile2 :"+m2.name2);
		System.out.println("Brand: "+m2.brand);
		

	}

}
