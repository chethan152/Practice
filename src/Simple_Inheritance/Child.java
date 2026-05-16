package Simple_Inheritance;

class Parent
{
	//static variable
	static int a=10;
	
}

public class Child extends Parent
{
	

	public static void main(String[] args) {
		System.out.println(a);
		System.out.println(Child.a);
		//Creating an object for Child class
		Child c=new Child();
		System.out.println(c.a);

	}

}
