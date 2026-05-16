package Inheritance;

	class Parent
	{
		
		String name="mn";
		int n1=20;
		public void demo1()
		{
			System.out.println("Parent method");
		}
	
	}



public class Child extends Parent
{
	String name="ch";
	static int n=10;
	
		public void demo()
		{
			System.out.println("child method");
		}
	
	 
	

	public static void main(String[] args) {
		System.out.println("main method");
		Parent p=new Child(); //upcasting-implicit
		System.out.println(p.name);
		System.out.println(p.n1);
		p.demo1();
		
		Child c=(Child)p;   //downcasting-explicit
		System.out.println(c.name);
		System.out.println(c.n);
		c.demo();
		
		
		
		
	}

}
