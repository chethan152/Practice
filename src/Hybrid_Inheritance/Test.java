package Hybrid_Inheritance;

class aGrand
{
	String land="10acres";
}

class bParent extends aGrand
{
	int houseno=1;
}

class cChild extends bParent
{
	String car="BMW";
	
}

class dChild extends bParent
{
	String bike="Duke";
}

public class Test {

	public static void main(String[] args) {
		//Creating an object for D class
		dChild d=new dChild();
		System.out.println("Bike: "+d.bike);
		System.out.println("Houseno: "+d.houseno);
		System.out.println("land: "+d.land);
		System.out.println("*******");
		
		//Creating an object for C class
		cChild c=new cChild();
		System.out.println("car: "+c.car);
		System.out.println("Houseno: "+c.houseno);
		System.out.println("land: "+c.land);

	}

}
