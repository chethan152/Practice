
package Multilevel_inheritance;

class GrandParent
{
	//non-static variable
	String land="12acres";
}

class Parent extends GrandParent
{
	//non-static variable
	int hno=1;
}

public class Son extends Parent
{
//non-static variable
	String car="audi";
	
	public static void main(String[] args) {
		//Creating an object for Son class
		Son s=new Son();
		System.out.println("land: "+s.land);
		System.out.println("house no: "+s.hno);
		System.out.println("car: "+s.car);
	}

}
