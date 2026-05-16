package Simple_Inheritance;

class Parent4
{
	//non-static variable
	String name="chethan";
	int id=1;
	
	//non-static method
	public void demo()
	{
		System.out.println("name: "+name);
		System.out.println("id: "+id);
	}
}

public class Child4 extends Parent4 
{
//non-static variable
	double price=10.0d;;
	
	public static void main(String[] args) {
		Parent4 p=new Parent4();
		System.out.println(p.name);
		System.out.println(p.id);
		
		//Creating an object for Child4 class
		Child4 c=new Child4();
		System.out.println(c.name);
		System.out.println(c.id);
		System.out.println(c.price);
		
		c.demo();
		

	}

}
