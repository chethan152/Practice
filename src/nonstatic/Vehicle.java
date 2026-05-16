package nonstatic;

class Car
{
	String name1;
	String name2;
}
public class Vehicle {
	

	public static void main(String[] args) {
		//Creating an object for Car class
		Car c1=new Car();
		Car c2=new Car();
		//Initializing non-static variable
		c1.name1="Honda";
		c2.name2="Maruti";
				//Fetching
				System.out.println("name1:"+c1.name1);
				System.out.println("name2:"+c2.name2);
		

	}

}
