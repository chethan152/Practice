package Package2;

import Package1.Employee1;

public class Student {
	Student()
	{
		System.out.println("const");
	}
	
	{
		System.out.println("non static block");
	}
static
{
	System.out.println("static block");
}
	public static void main(String[] args) {
		System.out.println("main");
		new Student();
		new Student();

	}

}
