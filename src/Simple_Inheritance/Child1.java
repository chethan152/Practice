package Simple_Inheritance;
class Parent1
{
	//static method
	public static void demo()
	{
		
		int a=10;
		System.out.println("a: "+a);
	}
}

public class Child1 extends Parent1
{

	public static void main(String[] args) {
		demo();
		Child1.demo();
		Child1 c1=new Child1();
		c1.demo();

	}

}
