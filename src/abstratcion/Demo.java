package abstratcion;

abstract public class Demo {
	//abstract method
	abstract public void add();
	//static variable
	static int n=1;
	//non-static variable
	String name="chethan";
	//static method
	static public void details()
	{
		System.out.println("static method");
	}
	public bb()
	{
		System.out.println("car details");
	}
	public kk(String name)
	{
		System.out.println("car1 details");
	}
	
	static
	{
		System.out.println("static block");
	}
	
	{
		System.out.println("non-static block");
	}
	
}
