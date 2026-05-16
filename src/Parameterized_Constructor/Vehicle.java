package Parameterized_Constructor;

public class Vehicle {
	
	//non-static variable
	String brand;
	double price;
	
	//Parameterized Constructor
	Vehicle(String name,double cost)
	{
		brand=name;
		price=cost;
//		System.out.println("brand: "+brand);
//		System.out.println("price: "+price);
	}

	public static void main(String[] args) {
		System.out.println("main");
		//creating an object for Vehicle class
		Vehicle v1=new Vehicle("ch",12000);
		Vehicle v2=new Vehicle("ac",43433);
		System.out.println(v1.brand);
		System.out.println(v1.price);
		System.out.println(v2.brand);
		System.out.println(v2.price);

	}

}
