package non_primitive_typecasting;

class Vehicle
{
	//no-static method
	public void engine()
	{
		System.out.println("Vehicle engine");
	}
}

public class Car extends Vehicle
{

	//non-static method
	public void details()
	{
		System.out.println("Car engine");
	}
	
	public static void main(String[] args) {
		System.out.println("main");
	Vehicle c=new Car();
	c.engine();
	//NOTE: Using upcasting,we can access only parent members Parent p=new Child();
	//downcasting syntax:  double d=10.0;
	double d=(double)i;
	Child c1=(Child)
	

	}

}
