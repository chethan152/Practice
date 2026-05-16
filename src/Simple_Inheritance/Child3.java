package Simple_Inheritance;

class Parent3
{
	
	
	//non-Static method
	public void demo()
	{
		System.out.println("non-static method");
	}
}

public class Child3 extends Parent3 
{

	public static void main(String[] args) {
		//Creating an object for Child3 object
		Child3 c3=new Child3();
		c3.demo();
		
		
		


	}

}
