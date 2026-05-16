package Parameterized_Constructor;

public class Student {
	//Parameterized constructor
	Student(String name)
	{
		System.out.println("name: "+name);
	}

	public static void main(String[] args) {
		System.out.println("main");
		//Creating an object for Student Class
		new Student("ch");
		new Student("mn");

	}

}
