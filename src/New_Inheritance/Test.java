package New_Inheritance;
import Inheritance.ATM;

public class Test{
	
	//constructor overloading based on order of occurance
	Test(String name,int empid)
	{
		System.out.println(name);
		System.out.println(empid);
	}
	
	Test(int empid,String name)
	{
		System.out.println(name);
		System.out.println(empid);
	}
	
	//Parameterized constructor
	Test(int n)
	{
		System.out.println("Parameterized constructor");
		System.out.println(n);
	}

	public static void main(String[] args) {
		new Test(30);
		System.out.println("*********");
		new Test("ch",1);
		System.out.println("*********");
		new Test(2,"la");
		
	}

}
