package non_primitive_typecasting;

class Parent11
{
	//non-static variable
	int hno=1;
	
	//non-static method
	public void engine()
	{
		System.out.println("parent engine");
	}
}

public class Child1 extends Parent11
{
	//non-static variable
	String name="chethan";
	
	//non-static method
	public void details()
	{
		System.out.println("child engine");
	}

	public static void main(String[] args) {
		//upcasting(implicit)
		Parent11 p=new Child1();
		System.out.println(p.hno);
		p.engine();
       //downcasting(explicit)
		Child1 c=(Child1)p;
		System.out.println(c.hno);
		c.engine();
		System.out.println(c.name);
		c.details();
	}

}
