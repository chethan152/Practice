package Simple_Inheritance;

class Parent2
{
	//non-static variable
	int a=10;
}

public class Child2 extends Parent2
{

	public static void main(String[] args) 
	{
	//Creating an object for Child2 object
		Child2 c2=new Child2();
		System.out.println(c2.a);
	}

}
